# frozen_string_literal: true

module RunApi
  module HappyWan
    # Type definitions and constants for HappyWan video generation, editing, and extension.
    module Types
      HAPPYWAN_MODEL = "happywan"
      HAPPYWAN_PRIME_MODEL = "happywan-prime"

      # A generated video file with a download URL.
      class MediaUrl < RunApi::Core::BaseModel
        optional :url, String
      end

      class TextToVideoResponse < RunApi::Core::TaskResponse
        required :id, String
        optional :status, String, enum: -> { RunApi::Core::TaskResponse::Status::ALL }
        optional :videos, [-> { MediaUrl }]
        optional :error, String
      end

      # Narrowed response returned by +run()+ once polling observes +status: "completed"+.
      class CompletedTextToVideoResponse < TextToVideoResponse
        required :videos, [-> { MediaUrl }]
      end
    end
  end
end
