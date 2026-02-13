package de.schulung.quarkus.recipes.domain;

import de.schulung.quarkus.recipes.domain.events.RecipeCreatedEvent;
import de.schulung.quarkus.recipes.domain.events.RecipeEvent;
import de.schulung.quarkus.recipes.domain.model.Difficulty;
import de.schulung.quarkus.recipes.domain.model.Recipe;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
@RequiredArgsConstructor
public class RecipesService {

  private final RecipesDao dao;
  private final Event<RecipeEvent> eventPublisher;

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

    eventPublisher.fire(new RecipeCreatedEvent(recipe));
  }
}
