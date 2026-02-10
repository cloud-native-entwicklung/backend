package de.schulung.quarkus.recipes;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
public class Recipe {

  /**
   * The recipe ID (read-only, assigned by the server).
   */
  @JsonProperty(access = JsonProperty.Access.READ_ONLY)
  private String id;
  /**
   * The recipe name.
   */
  private String name;
  /**
   * URL of the recipe image, absolute or relative.
   */
  private String img;
  /**
   * The number of servings.
   */
  private int servings;
  /**
   * The last edited timestamp (read-only, assigned by the server).
   */
  @JsonProperty(access = JsonProperty.Access.READ_ONLY)
  private OffsetDateTime lastEdited;
  /**
   * Preparation time in minutes.
   */
  private int duration;
  /**
   * Difficulty level of the recipe.
   */
  private Difficulty difficulty;
  /**
   * List of ingredients.
   */
  private List<Ingredient> ingredients;
  /**
   * Preparation instructions.
   */
  private String preparation;

}
