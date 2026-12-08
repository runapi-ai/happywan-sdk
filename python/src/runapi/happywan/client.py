"""HappyWan client."""

from __future__ import annotations

from typing import Any, Optional

from runapi.core import ProviderClient

from .resources.text_to_video import TextToVideo


class HappyWanClient(ProviderClient):
    """HappyWan video generation, editing, and extension client.

    Example::

        client = HappyWanClient(api_key="sk-...")
        result = client.text_to_video.run(
            model="happywan", prompt="A red vintage tram climbs a steep street at golden hour."
        )
    """

    def __init__(self, api_key: Optional[str] = None, **options: Any) -> None:
        super().__init__(api_key, **options)
        self.text_to_video = TextToVideo(self._http)
