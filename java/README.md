# HappyWan SDK for RunAPI

Generate, edit, and extend videos with synchronized audio using Alibaba HappyWan (`happywan` and `happywan-prime`).
One endpoint supports text-to-video, first-frame and first-and-last-frame generation, multi-reference video (images, videos, and audio), video editing, and video extension in 480p, 720p, or 1080p up to 45 seconds.
Create a task with `model`, then fetch its completed video URL by task ID or poll until completion.

[Model documentation](https://runapi.ai/models/happywan) · [Pricing](https://runapi.ai/models/happywan) · [SDK guide](https://runapi.ai/docs/resources/sdks)

```xml
<dependency>
  <groupId>ai.runapi</groupId>
  <artifactId>runapi-happywan</artifactId>
  <version>0.2.0</version>
</dependency>
```
