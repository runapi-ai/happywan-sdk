import { BaseClient, type ClientOptions } from '@runapi.ai/core';
import { TextToVideo } from './resources/text-to-video';

/**
 * HappyWan video generation, editing, and extension API client.
 */
export class HappyWanClient extends BaseClient {
  public readonly textToVideo: TextToVideo;

  constructor(options: ClientOptions = {}) {
    super(options);
    this.textToVideo = new TextToVideo(this.http);
  }
}
