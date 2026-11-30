package ai.runapi.gptimage26.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for text to image operations. */
public final class TextToImageModel extends Gptimage26Value {
  /** gpt-image-2.6-flare model slug. */
  public static final TextToImageModel GPT_IMAGE_2_6_FLARE = new TextToImageModel("gpt-image-2.6-flare");
  /** gpt-image-2.6-sunburst model slug. */
  public static final TextToImageModel GPT_IMAGE_2_6_SUNBURST = new TextToImageModel("gpt-image-2.6-sunburst");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public TextToImageModel(String value) {
    super(value);
  }
}
