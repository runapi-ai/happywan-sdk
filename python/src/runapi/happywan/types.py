"""HappyWan model constants and response models."""

from __future__ import annotations

from runapi.core import BaseModel, TaskResponse, optional, required

HAPPYWAN_MODEL = "happywan"
HAPPYWAN_PRIME_MODEL = "happywan-prime"


class MediaUrl(BaseModel):
    url = optional(str)


class TextToVideoResponse(TaskResponse):
    """Response for a HappyWan video task."""

    id = required(str)
    status = optional(str, enum=lambda: TaskResponse.Status.ALL)
    videos = optional([lambda: MediaUrl])
    error = optional(str)


class CompletedTextToVideoResponse(TextToVideoResponse):
    """Narrowed response from ``run()`` once polling observes completion."""

    videos = required([lambda: MediaUrl])
