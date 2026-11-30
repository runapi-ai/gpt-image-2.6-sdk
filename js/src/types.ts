import type { AsyncTaskStatus, TaskResponse } from '@runapi.ai/core';

/** Model slugs for GPT Image 2.6 operations. */
export type GptImage26Model = 'gpt-image-2.6-flare' | 'gpt-image-2.6-sunburst';
export type GptImage26TextToImageModel = GptImage26Model;
export type GptImage26EditImageModel = GptImage26Model;

/**
 * Output aspect ratio. 'auto' lets the model choose based on the prompt.
 * Unlike GPT Image 1.5, aspect_ratio is optional here.
 */
export type AspectRatio =
  | 'auto'
  | '1:1'
  | '3:2'
  | '2:3'
  | '4:3'
  | '3:4'
  | '5:4'
  | '4:5'
  | '16:9'
  | '9:16'
  | '2:1'
  | '1:2'
  | '3:1'
  | '1:3'
  | '21:9'
  | '9:21';

/** Output resolution tier. 2k and 4k require an explicit ratio other than auto; 4k excludes 1:1. */
export type Resolution = '1k' | '2k' | '4k';

/** Background: transparent, opaque, or auto. Omit to let the model choose. */
export type Background = 'transparent' | 'opaque' | 'auto';

/**
 * Parameters for GPT Image 2.6 text-to-image generation.
 * Unlike GPT Image 1.5, aspect_ratio and output_resolution are optional.
 */
export interface TextToImageParams {
  model: GptImage26TextToImageModel;
  /** Text description of the desired image. */
  prompt: string;
  /** Output aspect ratio. Optional; 'auto' lets the model decide. */
  aspect_ratio?: AspectRatio;
  /** Output resolution tier. 2k and 4k require an explicit ratio other than auto; 4k excludes 1:1. */
  output_resolution?: Resolution;
  /** Background: transparent, opaque, or auto. Omit to let the model choose. */
  background?: Background;
  /** Output image format. */
  output_format?: 'png' | 'jpeg' | 'webp';
  /** Webhook URL for completion notifications. */
  callback_url?: string;
}

/**
 * Parameters for GPT Image 2.6 image editing.
 * Applies prompt-guided edits to 1-16 source images.
 */
export interface EditImageParams {
  model: GptImage26EditImageModel;
  /** Text description of the desired edit. */
  prompt: string;
  /** Source image URLs to edit (1-16). */
  source_image_urls: string[];
  /** Output aspect ratio. Optional; 'auto' lets the model decide. */
  aspect_ratio?: AspectRatio;
  /** Output resolution tier. 2k and 4k require an explicit ratio other than auto; 4k excludes 1:1. */
  output_resolution?: Resolution;
  /** Background: transparent, opaque, or auto. Omit to let the model choose. */
  background?: Background;
  /** Output image format. */
  output_format?: 'png';
  /** Webhook URL for completion notifications. */
  callback_url?: string;
}

/** Acknowledged task with its server-assigned ID. */
export interface TaskCreateResponse {
  id: string;
  status: string;
  /** True when this idempotency key reused the original task. */
  task_replayed?: boolean;
}

/** A single generated image with its CDN URL. */
export interface Image {
  url: string;
}

/**
 * Generation result for a GPT Image 2.6 task.
 * `images` is populated once `status` reaches `'completed'`.
 */
export interface TextToImageResponse extends TaskResponse {
  id: string;
  status: AsyncTaskStatus;
  images?: Image[];
  error?: string;
  [key: string]: unknown;
}

/** Edit response -- same shape as generation. */
export type EditImageResponse = TextToImageResponse;
