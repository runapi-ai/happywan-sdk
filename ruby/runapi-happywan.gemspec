# frozen_string_literal: true

Dir.chdir(__dir__) do

  Gem::Specification.new do |spec|
    spec.name = "runapi-happywan"
    spec.version = "0.2.0"
    spec.metadata["runapi_slug"] = "happywan"
    spec.authors = ["RunAPI"]
    spec.email = ["contact@runapi.ai"]

    spec.summary = "HappyWan SDK for RunAPI"
    spec.description = "Generate, edit, and extend videos with synchronized audio using Alibaba HappyWan (`happywan` and `happywan-prime`).\nOne endpoint supports text-to-video, first-frame and first-and-last-frame generation, multi-reference video (images, videos, and audio), video editing, and video extension in 480p, 720p, or 1080p up to 45 seconds.\nCreate a task with `model`, then fetch its completed video URL by task ID or poll until completion."
    spec.homepage = "https://runapi.ai/models/happywan"
    spec.license = "Apache-2.0"
    spec.required_ruby_version = ">= 3.1.0"
    spec.metadata["homepage_uri"] = "https://runapi.ai/models/happywan"
    spec.metadata["documentation_uri"] = "https://github.com/runapi-ai/happywan-sdk/blob/main/ruby/README.md"
    spec.metadata["source_code_uri"] = "https://github.com/runapi-ai/happywan-sdk"
    spec.metadata["bug_tracker_uri"] = "https://github.com/runapi-ai/happywan-sdk/issues"
    spec.metadata["changelog_uri"] = "https://github.com/runapi-ai/happywan-sdk/blob/main/CHANGELOG.md"


    spec.files = Dir.glob("lib/**/*") + %w[LICENSE README.md]
    spec.extra_rdoc_files = ["README.md"]
        spec.require_paths = ["lib"]

    spec.add_dependency "runapi-core", "~> 0.6.1"
  end
end
