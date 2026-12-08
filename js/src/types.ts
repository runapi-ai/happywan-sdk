import { modelValues } from './contract_gen';
import type { AsyncTaskStatus, TaskResponse } from '@runapi.ai/core';

export const HappyWanModels = modelValues.textToVideo;
export type HappyWanTextToVideoModel = (typeof HappyWanModels)[keyof typeof HappyWanModels];

export type HappyWanReferenceTaskType = 'auto' | 'reference' | 'edit' | 'extend';
export type HappyWanOutputResolution = '480p' | '720p' | '1080p';
export type HappyWanAspectRatio = 'auto' | '21:9' | '16:9' | '4:3' | '1:1' | '3:4' | '9:16';

export interface TaskCreateResponse {
  id: string;
  status?: AsyncTaskStatus;
}

export interface Video {
  url: string;
}

export interface TextToVideoParams {
  model: HappyWanTextToVideoModel;
  /** Video generation prompt, up to 20,000 characters. Required when no image, video, or audio input is provided. */
  prompt?: string;
  /** Public first-frame image URL. Cannot be combined with reference_image_urls, reference_video_urls, or reference_audio_urls. */
  first_frame_image_url?: string;
  /** Public last-frame image URL. Requires first_frame_image_url. */
  last_frame_image_url?: string;
  /** Up to 10 public reference image URLs. */
  reference_image_urls?: string[];
  /** Up to 5 public reference video URLs. Required when reference_task_type is edit or extend. */
  reference_video_urls?: string[];
  /** Up to 5 public reference audio URLs. */
  reference_audio_urls?: string[];
  /** How reference inputs are used. Defaults to auto. */
  reference_task_type?: HappyWanReferenceTaskType;
  /** Output video resolution. Defaults to 1080p. */
  output_resolution?: HappyWanOutputResolution;
  /** Output aspect ratio. Defaults to auto. */
  aspect_ratio?: HappyWanAspectRatio;
  /** Output duration in seconds: -1 (auto) or 2 to 45. Defaults to -1. */
  duration_seconds?: number;
  /** Whether to generate synchronized audio. Defaults to true. */
  generate_audio?: boolean;
  /** Webhook URL for asynchronous task updates. */
  callback_url?: string;
}

export interface TextToVideoResponse extends TaskResponse {
  videos?: Video[];
}

export type CompletedTextToVideoResponse = TextToVideoResponse & {
  status: 'completed';
  videos: Video[];
};
