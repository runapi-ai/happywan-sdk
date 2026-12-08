package happywan

import "github.com/runapi-ai/core-sdk/go/core"

// TextToVideoModel selects the HappyWan video generation tier.
type TextToVideoModel string

// ReferenceTaskType controls how reference media inputs are used.
type ReferenceTaskType string

// OutputResolution controls the output video resolution.
type OutputResolution string

// AspectRatio controls the output video aspect ratio.
type AspectRatio string

// TaskStatus is the async task lifecycle state (e.g. "processing", "completed", "failed").
type TaskStatus string

const (
	ModelHappyWan      TextToVideoModel = "happywan"
	ModelHappyWanPrime TextToVideoModel = "happywan-prime"

	ReferenceTaskTypeAuto      ReferenceTaskType = "auto"
	ReferenceTaskTypeReference ReferenceTaskType = "reference"
	ReferenceTaskTypeEdit      ReferenceTaskType = "edit"
	ReferenceTaskTypeExtend    ReferenceTaskType = "extend"

	OutputResolution480P  OutputResolution = "480p"
	OutputResolution720P  OutputResolution = "720p"
	OutputResolution1080P OutputResolution = "1080p"

	AspectRatioAuto AspectRatio = "auto"
	AspectRatio219  AspectRatio = "21:9"
	AspectRatio169  AspectRatio = "16:9"
	AspectRatio43   AspectRatio = "4:3"
	AspectRatio11   AspectRatio = "1:1"
	AspectRatio34   AspectRatio = "3:4"
	AspectRatio916  AspectRatio = "9:16"
)

// AsyncTaskResponse carries the task ID, lifecycle status, and error for HappyWan async operations.
type AsyncTaskResponse struct {
	Usage  *core.TaskUsage `json:"usage,omitempty"`
	ID     string          `json:"id"`
	Status TaskStatus      `json:"status"`
	Error  string          `json:"error,omitempty"`
}

func (r AsyncTaskResponse) GetID() string     { return r.ID }
func (r AsyncTaskResponse) GetStatus() string { return string(r.Status) }
func (r AsyncTaskResponse) GetError() string  { return r.Error }

// Video holds a URL to a generated video file.
type Video struct {
	URL string `json:"url"`
}

// TextToVideoResponse is the completed result of a HappyWan video task.
type TextToVideoResponse struct {
	AsyncTaskResponse
	Videos []Video `json:"videos,omitempty"`
}

// TextToVideoParams configures HappyWan video generation, frame-guided generation,
// multi-reference generation, video editing, and video extension.
type TextToVideoParams struct {
	Model              TextToVideoModel  `json:"model" help:"required; model slug"`
	Prompt             string            `json:"prompt,omitempty" help:"optional when image, video, or audio input is provided; up to 20000 characters"`
	FirstFrameImageURL string            `json:"first_frame_image_url,omitempty" help:"optional; public first-frame image URL; cannot combine with reference inputs"`
	LastFrameImageURL  string            `json:"last_frame_image_url,omitempty" help:"optional; public last-frame image URL; requires first_frame_image_url"`
	ReferenceImageURLs []string          `json:"reference_image_urls,omitempty" help:"optional; up to 10 public reference image URLs; cannot combine with first/last frame"`
	ReferenceVideoURLs []string          `json:"reference_video_urls,omitempty" help:"optional; up to 5 public reference video URLs; required for edit or extend"`
	ReferenceAudioURLs []string          `json:"reference_audio_urls,omitempty" help:"optional; up to 5 public reference audio URLs; cannot combine with first/last frame"`
	ReferenceTaskType  ReferenceTaskType `json:"reference_task_type,omitempty" help:"optional; how reference inputs are used; Default: auto"`
	OutputResolution   OutputResolution  `json:"output_resolution,omitempty" help:"optional; output video resolution; Default: 1080p"`
	AspectRatio        AspectRatio       `json:"aspect_ratio,omitempty" help:"optional; output aspect ratio; Default: auto"`
	DurationSeconds    *int              `json:"duration_seconds,omitempty" help:"optional; -1 (auto) or 2 to 45 seconds; Default: -1"`
	GenerateAudio      *bool             `json:"generate_audio,omitempty" help:"optional; whether to generate synchronized audio; Default: true"`
	CallbackURL        string            `json:"callback_url,omitempty" help:"optional; webhook URL"`
}
