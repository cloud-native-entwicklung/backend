package de.schulung.quarkus.recipes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

@ApplicationScoped
public class RecipesService {

  private final Map<String, Recipe> recipes = new ConcurrentHashMap<>();

  public Stream<Recipe> findAll() {
    return recipes
      .values()
      .stream();
  }

  public Optional<Recipe> findById(String id) {
    return Optional
      .ofNullable(recipes.get(id));
  }

  public void create(
    @Valid
    Recipe recipe
  ) {

    final var id = UUID.randomUUID().toString();
    recipe.setId(id);
    recipe.setLastEdited(OffsetDateTime.now());

    if (null == recipe.getImg()) {
      recipe.setImg("/recipe_pictures/default.jpg");
    }

    if (null == recipe.getDifficulty()) {
      recipe.setDifficulty(Difficulty.medium);
    }

    recipes.put(id, recipe);
  }
}
