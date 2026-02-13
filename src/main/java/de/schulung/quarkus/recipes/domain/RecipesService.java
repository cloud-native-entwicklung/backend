package de.schulung.quarkus.recipes.domain;

import de.schulung.quarkus.recipes.domain.model.Difficulty;
import de.schulung.quarkus.recipes.domain.model.Recipe;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
@RequiredArgsConstructor
public class RecipesService {

  private final RecipesDao dao;

  public Stream<Recipe> findAll() {
    return dao.findAll();
  }

  public Optional<Recipe> findById(String id) {
    return dao.findById(id);
  }

  public void create(
    @Valid
    Recipe recipe
  ) {
    recipe.setLastEdited(OffsetDateTime.now());

    if (null == recipe.getImg()) {
      recipe.setImg("/recipe_pictures/default.jpg");
    }

    if (null == recipe.getDifficulty()) {
      recipe.setDifficulty(Difficulty.MEDIUM);
    }

    dao.save(recipe);
  }
}
