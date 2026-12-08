package happywan

import (
	"context"
	"encoding/json"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/runapi-ai/core-sdk/go/option"
)

func TestTextToVideoCreateAndGet(t *testing.T) {
	requests := 0
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		requests++
		w.Header().Set("Content-Type", "application/json")
		if requests == 1 {
			if r.Method != http.MethodPost || r.URL.Path != "/api/v1/happywan/text_to_video" {
				t.Errorf("unexpected create: %s %s", r.Method, r.URL.Path)
			}
			var body map[string]any
			if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
				t.Errorf("decode body: %v", err)
			}
			if body["model"] != "happywan-prime" || body["output_resolution"] != "720p" || body["duration_seconds"] != float64(10) || body["generate_audio"] != false {
				t.Errorf("unexpected body: %#v", body)
			}
			_, _ = w.Write([]byte(`{"id":"task_hw_1","status":"processing"}`))
		} else {
			if r.Method != http.MethodGet || r.URL.Path != "/api/v1/happywan/text_to_video/task_hw_1" {
				t.Errorf("unexpected get: %s %s", r.Method, r.URL.Path)
			}
			_, _ = w.Write([]byte(`{"id":"task_hw_1","status":"completed","videos":[{"url":"https://tempfile.runapi.ai/example/happywan.mp4"}]}`))
		}
	}))
	defer server.Close()

	client, err := NewClient(option.WithAPIKey("test"), option.WithBaseURL(server.URL))
	if err != nil {
		t.Fatal(err)
	}
	duration := 10
	audio := false
	created, err := client.TextToVideo.Create(context.Background(), TextToVideoParams{
		Model:            ModelHappyWanPrime,
		Prompt:           "A tram climbs a steep hill at sunset.",
		OutputResolution: OutputResolution720P,
		AspectRatio:      AspectRatio169,
		DurationSeconds:  &duration,
		GenerateAudio:    &audio,
	})
	if err != nil || created.ID != "task_hw_1" {
		t.Fatalf("create: %v %v", created, err)
	}
	result, err := client.TextToVideo.Get(context.Background(), created.ID)
	if err != nil {
		t.Fatal(err)
	}
	if result.Status != "completed" || len(result.Videos) != 1 || result.Videos[0].URL != "https://tempfile.runapi.ai/example/happywan.mp4" {
		t.Fatalf("result: %#v", result)
	}
}
