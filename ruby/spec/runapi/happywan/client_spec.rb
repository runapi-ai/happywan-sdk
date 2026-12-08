# frozen_string_literal: true

require "spec_helper"

RSpec.describe RunApi::HappyWan::Client do
  let(:http) { instance_double(RunApi::Core::HttpClient) }

  before do
    allow(RunApi::Core::HttpClient).to receive(:new).and_return(http)
  end

  after { RunApi.api_key = nil }

  it "exposes text_to_video resource accessor" do
    client = described_class.new(api_key: "test-key")
    expect(client.text_to_video).to be_a(RunApi::HappyWan::Resources::TextToVideo)
  end

  it "creates, polls, and narrows completed video responses" do
    client = described_class.new(api_key: "test-key")
    expect(http).to receive(:request).with(
      :post,
      "/api/v1/happywan/text_to_video",
      body: {model: "happywan-prime", prompt: "A tram climbs a steep hill.", output_resolution: "720p", duration_seconds: 10}
    ).and_return({"id" => "task_hw_1", "status" => "processing"})

    expect(http).to receive(:request).with(
      :get,
      "/api/v1/happywan/text_to_video/task_hw_1"
    ).and_return({
      "id" => "task_hw_1",
      "status" => "completed",
      "videos" => [{"url" => "https://tempfile.runapi.ai/example/happywan.mp4"}]
    })

    result = client.text_to_video.run(
      model: "happywan-prime",
      prompt: "A tram climbs a steep hill.",
      output_resolution: "720p",
      duration_seconds: 10,
      callback_url: nil
    )

    expect(result).to be_a(RunApi::HappyWan::Types::CompletedTextToVideoResponse)
    expect(result.videos.first.url).to eq("https://tempfile.runapi.ai/example/happywan.mp4")
  end
end
