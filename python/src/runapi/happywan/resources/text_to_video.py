"""HappyWan text-to-video resource."""

from __future__ import annotations

from typing import Any, Optional

from runapi.core import RequestOptions, Resource

from ..types import (
    CompletedTextToVideoResponse,
    TextToVideoResponse,
)


class TextToVideo(Resource):
    """Generate, edit, and extend videos with HappyWan models."""

    ENDPOINT = "/api/v1/happywan/text_to_video"

    RESPONSE_CLASS = TextToVideoResponse
    COMPLETED_RESPONSE_CLASS = CompletedTextToVideoResponse

    def run(self, options: Optional[RequestOptions] = None, **params: Any) -> Any:
        """Create a video task and poll until it completes."""
        task = self.create(options=options, **params)
        return self._poll_until_complete(lambda: self.get(task.id, options=options))

    def create(self, options: Optional[RequestOptions] = None, **params: Any) -> Any:
        """Create a video task and return immediately with a task ID."""
        body = self._compact_params(params)
        return self._request("post", self.ENDPOINT, body=body, options=options)

    def get(self, task_id: str, options: Optional[RequestOptions] = None) -> Any:
        """Fetch the current status of a video task."""
        return self._request("get", f"{self.ENDPOINT}/{task_id}", options=options)
