package ai.runapi.happywan.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for text to video operations. */
public final class TextToVideoModel extends HappywanValue {
  /** happywan model slug. */
  public static final TextToVideoModel HAPPYWAN = new TextToVideoModel("happywan");
  /** happywan-prime model slug. */
  public static final TextToVideoModel HAPPYWAN_PRIME = new TextToVideoModel("happywan-prime");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public TextToVideoModel(String value) {
    super(value);
  }
}
