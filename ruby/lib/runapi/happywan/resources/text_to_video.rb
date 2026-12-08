# frozen_string_literal: true

module RunApi
  module HappyWan
    module Resources
      # HappyWan video generation, editing, and extension resource.
      class TextToVideo
        include RunApi::Core::ResourceHelpers

        ENDPOINT = "/api/v1/happywan/text_to_video"

        RESPONSE_CLASS = Types::TextToVideoResponse
        COMPLETED_RESPONSE_CLASS = Types::CompletedTextToVideoResponse

        def initialize(http)
          @http = http
        end

        # Create a video task and wait until complete.
        #
        # @param params [Hash] video generation parameters
        # @return [RunApi::HappyWan::Types::CompletedTextToVideoResponse] completed task with videos
        def run(options: nil, **params)
          task = create(options: options, **params)
          poll_until_complete { get(task.id, options: options) }
        end

        # Create a video task.
        #
        # @param params [Hash] video generation parameters
        # @return [RunApi::HappyWan::Types::TextToVideoResponse] task creation result with id
        def create(options: nil, **params)
          params = compact_params(params)
          request(:post, ENDPOINT, body: params, options: options)
        end

        # Get video task status by task ID.
        #
        # @param id [String] task ID
        # @return [RunApi::HappyWan::Types::TextToVideoResponse] current task status
        def get(id, options: nil)
          request(:get, "#{ENDPOINT}/#{id}", options: options)
        end
      end
    end
  end
end
