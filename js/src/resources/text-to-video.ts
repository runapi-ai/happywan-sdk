import type { HttpClient, PollingOptions, RequestOptions } from '@runapi.ai/core';
import { compactParams } from '@runapi.ai/core';
import { pollUntilComplete } from '@runapi.ai/core/internal';
import type {
  CompletedTextToVideoResponse,
  TaskCreateResponse,
  TextToVideoParams,
  TextToVideoResponse,
} from '../types';

const ENDPOINT = '/api/v1/happywan/text_to_video';

export class TextToVideo {
  constructor(private readonly http: HttpClient) {}

  async run(
    params: TextToVideoParams,
    options?: RequestOptions & PollingOptions
  ): Promise<CompletedTextToVideoResponse> {
    const { id } = await this.create(params, options);
    return pollUntilComplete<CompletedTextToVideoResponse>(
      () => this.http.request<CompletedTextToVideoResponse>('GET', `${ENDPOINT}/${id}`, options ?? {}),
      {
        maxWaitMs: options?.maxWaitMs,
        pollIntervalMs: options?.pollIntervalMs,
      }
    );
  }

  async create(params: TextToVideoParams, options?: RequestOptions): Promise<TaskCreateResponse> {
    return this.http.request<TaskCreateResponse>('POST', ENDPOINT, {
      body: compactParams(params),
      ...options,
    });
  }

  async get(id: string, options?: RequestOptions): Promise<TextToVideoResponse> {
    return this.http.request<TextToVideoResponse>('GET', `${ENDPOINT}/${id}`, options ?? {});
  }
}
