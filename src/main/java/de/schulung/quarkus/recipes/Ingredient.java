package de.schulung.quarkus.recipes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Ingredient {

  /**
   * The ingredient name.
   */
  private String name;
  /**
   * The quantity of the ingredient.
   */
  private double quantity;
  /**
   * The unit of the ingredient.
   */
  private IngredientUnit unit;

}
