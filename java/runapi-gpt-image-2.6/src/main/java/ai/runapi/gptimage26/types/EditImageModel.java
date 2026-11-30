package ai.runapi.gptimage26.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for edit image operations. */
public final class EditImageModel extends Gptimage26Value {
  /** gpt-image-2.6-flare model slug. */
  public static final EditImageModel GPT_IMAGE_2_6_FLARE = new EditImageModel("gpt-image-2.6-flare");
  /** gpt-image-2.6-sunburst model slug. */
  public static final EditImageModel GPT_IMAGE_2_6_SUNBURST = new EditImageModel("gpt-image-2.6-sunburst");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public EditImageModel(String value) {
    super(value);
  }
}
