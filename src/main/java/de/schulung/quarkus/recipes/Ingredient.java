package de.schulung.quarkus.recipes;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "Ingredient")
@Table(name = "ingredients")
@Getter
@Setter
public class Ingredient {

  /**
   * The ingredient ID (internal, not exposed via JSON).
   */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @JsonIgnore
  private Long id;
  /**
   * The ingredient name.
   */
  @NotNull
  @Size(min = 1, max = 100)
  private String name;
  /**
   * The quantity of the ingredient.
   */
  @Positive
  private double quantity;
  /**
   * The unit of the ingredient.
   */
  @NotNull
  @Enumerated(EnumType.STRING)
  private IngredientUnit unit;

}
