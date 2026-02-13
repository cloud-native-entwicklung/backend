package de.schulung.quarkus.recipes.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import de.schulung.quarkus.recipes.shared.validation.ValidUrl;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Entity(name = "Recipe")
@Table(name = "recipes")
@Getter
@Setter
public class Recipe {

  /**
   * The recipe ID (read-only, assigned by the server).
   */
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @JsonProperty(access = JsonProperty.Access.READ_ONLY)
  private String id;
  /**
   * The recipe name.
   */
  @NotNull
  @Size(min = 1, max = 100)
  private String name;
  /**
   * URL of the recipe image, absolute or relative.
   */
  @ValidUrl
  private String img;
  /**
   * The number of servings.
   */
  @Min(1)
  private int servings;
  /**
   * The last edited timestamp (read-only, assigned by the server).
   */
  @JsonProperty(access = JsonProperty.Access.READ_ONLY)
  private OffsetDateTime lastEdited;
  /**
   * Preparation time in minutes.
   */
  @Min(1)
  private int duration;
  /**
   * Difficulty level of the recipe.
   */
  private Difficulty difficulty;
  /**
   * List of ingredients.
   */
  @NotNull
  @Size(max = 100)
  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  @JoinColumn(name = "recipe_id")
  private List<@Valid @NotNull Ingredient> ingredients;
  /**
   * Preparation instructions.
   */
  @NotNull
  @Size(max = 2000)
  @Column(length = 2000)
  private String preparation;

}
