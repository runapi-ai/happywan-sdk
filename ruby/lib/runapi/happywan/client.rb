# frozen_string_literal: true

module RunApi
  module HappyWan
    # HappyWan video generation, editing, and extension API client.
    #
    # @example
    #   client = RunApi::HappyWan::Client.new(api_key: "your-api-key")
    #   result = client.text_to_video.run(
    #     model: "happywan", prompt: "A red vintage tram climbs a steep street at golden hour."
    #   )
    class Client < RunApi::Core::Client
      # @return [Resources::TextToVideo] Video generation, frame-guided, multi-reference, edit, and extend resource.
      attr_reader :text_to_video

      def initialize(api_key: nil, **options)
        super
        @text_to_video = Resources::TextToVideo.new(http)
      end
    end
  end
end
