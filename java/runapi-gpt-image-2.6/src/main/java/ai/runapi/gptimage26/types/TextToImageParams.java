package ai.runapi.gptimage26.types;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Parameters for text to image operations. */
public final class TextToImageParams {
  private final String model;
  private final String prompt;
  private final String aspectRatio;
  private final String outputResolution;
  private final String outputFormat;
  private final String background;
  private final String callbackUrl;

  private TextToImageParams(Builder builder) {
    this.model = builder.model;
    this.prompt = builder.prompt;
    this.aspectRatio = builder.aspectRatio;
    this.outputResolution = builder.outputResolution;
    this.outputFormat = builder.outputFormat;
    this.background = builder.background;
    this.callbackUrl = builder.callbackUrl;
  }

  /** Creates a new TextToImageParams builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Returns the RunAPI action key for this request. */
  public String action() {
    return "gpt-image-2.6/text-to-image";
  }

  /** Converts these parameters to the JSON request body shape. */
  public Map<String, Object> toMap() {
    Map<String, Object> raw = new LinkedHashMap<String, Object>();
    raw.put("model", Gptimage26ParamUtils.wireValue(model));
    raw.put("prompt", Gptimage26ParamUtils.wireValue(prompt));
    raw.put("aspect_ratio", Gptimage26ParamUtils.wireValue(aspectRatio));
    raw.put("output_resolution", Gptimage26ParamUtils.wireValue(outputResolution));
    raw.put("output_format", Gptimage26ParamUtils.wireValue(outputFormat));
    raw.put("background", Gptimage26ParamUtils.wireValue(background));
    raw.put("callback_url", Gptimage26ParamUtils.wireValue(callbackUrl));
    return Gptimage26ParamUtils.compact(raw);
  }



  /** Builder for {@link TextToImageParams}. */
  public static final class Builder {
    private String model;
    private String prompt;
    private String aspectRatio;
    private String outputResolution;
    private String outputFormat;
    private String background;
    private String callbackUrl;

    private Builder() {}

    /** Sets the model slug using a typed model value. */
    public Builder model(TextToImageModel value) {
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

    /** Sets the output aspect ratio. Resolutions 2k and 4k require an explicit ratio other than auto. */
    public Builder aspectRatio(String value) {
      this.aspectRatio = value;
      return this;
    }

    /** Sets the output resolution: 1k, 2k, or 4k. Resolutions 2k and 4k require an explicit ratio other than auto; 4k excludes 1:1. */
    public Builder outputResolution(String value) {
      this.outputResolution = value;
      return this;
    }

    /** Sets the output format: png, jpeg, or webp. Defaults to png when omitted. */
    public Builder outputFormat(String value) {
      this.outputFormat = value;
      return this;
    }

    /** Background: transparent, opaque, or auto. Omit to let the model choose. */
    public Builder background(String value) {
      this.background = value;
      return this;
    }

    /** Sets the webhook URL for task completion notifications. */
    public Builder callbackUrl(String value) {
      this.callbackUrl = value;
      return this;
    }

    /** Builds immutable text to image parameters. */
    public TextToImageParams build() {
      return new TextToImageParams(this);
    }
  }
}
