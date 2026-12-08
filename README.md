<p align="center"><a href="https://runapi.ai"><img src="https://runapi.ai/icon.svg" height="56" alt="RunAPI"></a></p>

<p align="center"><a href="https://github.com/runapi-ai/happywan-sdk">HappyWan API SDK for RunAPI</a></p>

HappyWan API SDKs for JavaScript, Python, Ruby, Go, Java, and PHP on RunAPI.

[![npm](https://img.shields.io/npm/v/@runapi.ai/happywan)](https://www.npmjs.com/package/@runapi.ai/happywan)
[![PyPI](https://img.shields.io/pypi/v/runapi-happywan)](https://pypi.org/project/runapi-happywan/)
[![RubyGems](https://img.shields.io/gem/v/runapi-happywan)](https://rubygems.org/gems/runapi-happywan)
[![Go Reference](https://pkg.go.dev/badge/github.com/runapi-ai/happywan-sdk/go.svg)](https://pkg.go.dev/github.com/runapi-ai/happywan-sdk/go)
[![License](https://img.shields.io/github/license/runapi-ai/happywan-sdk)](https://github.com/runapi-ai/happywan-sdk/blob/main/LICENSE)

Generate, edit, and extend videos with synchronized audio using Alibaba HappyWan (`happywan` and `happywan-prime`).
One endpoint covers text-to-video, first-frame and first-and-last-frame generation, multi-reference video (images, videos, and audio), video editing, and video extension in 480p, 720p, or 1080p up to 45 seconds.
Use `create()` and `get()` for asynchronous workflows, or `run()` to poll until completion.

## Install

```bash
npm install @runapi.ai/happywan
pip install runapi-happywan
```

See the [SDK guides](https://runapi.ai/docs/resources/sdks) for Python, Ruby, Go, and Java installation.
The [PHP package](https://github.com/runapi-ai/happywan-php) has its own Composer installation guide.

## References

- [API reference](https://runapi.ai/docs/api/happywan/text-to-video)
- [Models and pricing](https://runapi.ai/models/happywan)

## License

Licensed under the Apache License, Version 2.0.
