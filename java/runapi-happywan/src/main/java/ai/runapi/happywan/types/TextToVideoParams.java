package ai.runapi.happywan.types;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Parameters for text to video operations. */
public final class TextToVideoParams {
  private final String model;
  private final String prompt;
  private final String firstFrameImageUrl;
  private final String lastFrameImageUrl;
  private final List<String> referenceImageUrls;
  private final List<String> referenceVideoUrls;
  private final List<String> referenceAudioUrls;
  private final String referenceTaskType;
  private final String outputResolution;
  private final String aspectRatio;
  private final Integer durationSeconds;
  private final Boolean generateAudio;
  private final String callbackUrl;

  private TextToVideoParams(Builder builder) {
    this.model = builder.model;
    this.prompt = builder.prompt;
    this.firstFrameImageUrl = builder.firstFrameImageUrl;
    this.lastFrameImageUrl = builder.lastFrameImageUrl;
    this.referenceImageUrls = HappywanParamUtils.strings(builder.referenceImageUrls);
    this.referenceVideoUrls = HappywanParamUtils.strings(builder.referenceVideoUrls);
    this.referenceAudioUrls = HappywanParamUtils.strings(builder.referenceAudioUrls);
    this.referenceTaskType = builder.referenceTaskType;
    this.outputResolution = builder.outputResolution;
    this.aspectRatio = builder.aspectRatio;
    this.durationSeconds = builder.durationSeconds;
    this.generateAudio = builder.generateAudio;
    this.callbackUrl = builder.callbackUrl;
  }

  /** Creates a new TextToVideoParams builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Returns the RunAPI action key for this request. */
  public String action() {
    return "happywan/text-to-video";
  }

  /** Converts these parameters to the JSON request body shape. */
  public Map<String, Object> toMap() {
    Map<String, Object> raw = new LinkedHashMap<String, Object>();
    raw.put("model", HappywanParamUtils.wireValue(model));
    raw.put("prompt", HappywanParamUtils.wireValue(prompt));
    raw.put("first_frame_image_url", HappywanParamUtils.wireValue(firstFrameImageUrl));
    raw.put("last_frame_image_url", HappywanParamUtils.wireValue(lastFrameImageUrl));
    raw.put("reference_image_urls", HappywanParamUtils.wireValue(referenceImageUrls));
    raw.put("reference_video_urls", HappywanParamUtils.wireValue(referenceVideoUrls));
    raw.put("reference_audio_urls", HappywanParamUtils.wireValue(referenceAudioUrls));
    raw.put("reference_task_type", HappywanParamUtils.wireValue(referenceTaskType));
    raw.put("output_resolution", HappywanParamUtils.wireValue(outputResolution));
    raw.put("aspect_ratio", HappywanParamUtils.wireValue(aspectRatio));
    raw.put("duration_seconds", HappywanParamUtils.wireValue(durationSeconds));
    raw.put("generate_audio", HappywanParamUtils.wireValue(generateAudio));
    raw.put("callback_url", HappywanParamUtils.wireValue(callbackUrl));
    return HappywanParamUtils.compact(raw);
  }



  /** Builder for {@link TextToVideoParams}. */
  public static final class Builder {
    private String model;
    private String prompt;
    private String firstFrameImageUrl;
    private String lastFrameImageUrl;
    private List<String> referenceImageUrls;
    private List<String> referenceVideoUrls;
    private List<String> referenceAudioUrls;
    private String referenceTaskType;
    private String outputResolution;
    private String aspectRatio;
    private Integer durationSeconds;
    private Boolean generateAudio;
    private String callbackUrl;

    private Builder() {}

    /** Sets the model slug using a typed model value. */
    public Builder model(TextToVideoModel value) {
      this.model = java.util.Objects.requireNonNull(value, "model").value();
      return this;
    }

    /** Sets the model slug using a string value. */
    public Builder model(String value) {
      this.model = value;
      return this;
    }


    /** Sets the text prompt. */
    public Builder prompt(String value) {
      this.prompt = value;
      return this;
    }

    /** Sets the first frame image URL. */
    public Builder firstFrameImageUrl(String value) {
      this.firstFrameImageUrl = value;
      return this;
    }

    /** Sets the last frame image URL. */
    public Builder lastFrameImageUrl(String value) {
      this.lastFrameImageUrl = value;
      return this;
    }

    /** Sets the reference image URLs. */
    public Builder referenceImageUrls(List<String> value) {
      this.referenceImageUrls = value;
      return this;
    }

    /** Sets the reference video URLs. */
    public Builder referenceVideoUrls(List<String> value) {
      this.referenceVideoUrls = value;
      return this;
    }

    /** Sets the reference audio URLs. */
    public Builder referenceAudioUrls(List<String> value) {
      this.referenceAudioUrls = value;
      return this;
    }

    /** Sets the reference task type. */
    public Builder referenceTaskType(String value) {
      this.referenceTaskType = value;
      return this;
    }

    /** Sets the output resolution. */
    public Builder outputResolution(String value) {
      this.outputResolution = value;
      return this;
    }

    /** Sets the output aspect ratio. */
    public Builder aspectRatio(String value) {
      this.aspectRatio = value;
      return this;
    }

    /** Sets the duration in seconds. */
    public Builder durationSeconds(int value) {
      this.durationSeconds = value;
      return this;
    }

    /** Sets the generate audio. */
    public Builder generateAudio(boolean value) {
      this.generateAudio = value;
      return this;
    }

    /** Sets the webhook URL for task completion notifications. */
    public Builder callbackUrl(String value) {
      this.callbackUrl = value;
      return this;
    }

    /** Builds immutable text to video parameters. */
    public TextToVideoParams build() {
      return new TextToVideoParams(this);
    }
  }
}
