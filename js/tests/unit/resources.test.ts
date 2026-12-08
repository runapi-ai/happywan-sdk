import { describe, expect, it, vi } from 'vitest';
import type { HttpClient } from '@runapi.ai/core';
import { HappyWanClient } from '../../src';

describe('HappyWanClient', () => {
  it('posts create and polls get for textToVideo', async () => {
    const request = vi
      .fn()
      .mockResolvedValueOnce({ id: 'task_hw_1', status: 'processing' })
      .mockResolvedValueOnce({
        id: 'task_hw_1',
        status: 'completed',
        videos: [{ url: 'https://tempfile.runapi.ai/example/happywan.mp4' }],
      });
    const client = new HappyWanClient({ apiKey: 'test-key' });
    (client as unknown as { http: HttpClient }).http = { request } as unknown as HttpClient;
    (client.textToVideo as unknown as { http: HttpClient }).http = { request } as unknown as HttpClient;

    const result = await client.textToVideo.run(
      {
        model: 'happywan-prime',
        prompt: 'A red vintage tram climbs a steep street at golden hour.',
        output_resolution: '720p',
        aspect_ratio: '16:9',
        duration_seconds: 10,
        generate_audio: true,
      },
      { pollIntervalMs: 1 }
    );

    expect(request).toHaveBeenNthCalledWith(1, 'POST', '/api/v1/happywan/text_to_video', {
      body: {
        model: 'happywan-prime',
        prompt: 'A red vintage tram climbs a steep street at golden hour.',
        output_resolution: '720p',
        aspect_ratio: '16:9',
        duration_seconds: 10,
        generate_audio: true,
      },
      pollIntervalMs: 1,
    });
    expect(request).toHaveBeenNthCalledWith(2, 'GET', '/api/v1/happywan/text_to_video/task_hw_1', {
      pollIntervalMs: 1,
    });
    expect(result.status).toBe('completed');
    expect(result.videos[0].url).toBe('https://tempfile.runapi.ai/example/happywan.mp4');
  });
});
