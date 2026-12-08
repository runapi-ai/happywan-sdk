"""Unit tests for the HappyWan Python SDK."""

from __future__ import annotations

import pytest
from runapi.core import AuthenticationError, config
from runapi.happywan import HappyWanClient
from runapi.happywan.resources.text_to_video import TextToVideo
from runapi.happywan.types import CompletedTextToVideoResponse, TextToVideoResponse


class FakeHttp:
    def __init__(self, *responses):
        self._responses = list(responses)
        self.calls = []

    def request(self, method, path, body=None, options=None):
        self.calls.append((method, path, body))
        if self._responses:
            return self._responses.pop(0)
        return {"id": "task_1", "status": "pending"}


@pytest.fixture(autouse=True)
def reset_config(monkeypatch):
    monkeypatch.delenv("RUNAPI_API_KEY", raising=False)
    monkeypatch.setattr(config, "api_key", None)
    yield


def test_accepts_api_key_parameter():
    assert isinstance(HappyWanClient(api_key="k", http_client=FakeHttp()), HappyWanClient)


def test_raises_without_api_key():
    with pytest.raises(AuthenticationError, match="API key is required"):
        HappyWanClient()


def test_exposes_resource_accessor():
    fake = FakeHttp()
    client = HappyWanClient(api_key="k", http_client=fake)
    assert isinstance(client.text_to_video, TextToVideo)
    assert client.text_to_video._http is fake


def test_text_to_video_create_and_get():
    fake = FakeHttp({"id": "t1", "status": "processing"}, {"id": "t1", "status": "processing"})
    client = HappyWanClient(api_key="k", http_client=fake)
    created = client.text_to_video.create(
        model="happywan-prime",
        prompt="A tram climbs a steep hill.",
        output_resolution="720p",
        duration_seconds=10,
        callback_url=None,
    )
    assert isinstance(created, TextToVideoResponse)
    client.text_to_video.get("t1")
    assert fake.calls == [
        (
            "post",
            "/api/v1/happywan/text_to_video",
            {
                "model": "happywan-prime",
                "prompt": "A tram climbs a steep hill.",
                "output_resolution": "720p",
                "duration_seconds": 10,
            },
        ),
        ("get", "/api/v1/happywan/text_to_video/t1", None),
    ]


def test_run_narrows_completed_type():
    fake = FakeHttp(
        {"id": "t1", "status": "processing"},
        {"id": "t1", "status": "completed", "videos": [{"url": "https://tempfile.runapi.ai/example/happywan.mp4"}]},
    )
    client = HappyWanClient(api_key="k", http_client=fake)
    result = client.text_to_video.run(model="happywan", prompt="A serene river at sunset.")
    assert isinstance(result, CompletedTextToVideoResponse)
    assert result.videos[0].url == "https://tempfile.runapi.ai/example/happywan.mp4"
