package de.schulung.quarkus.recipes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
@RequiredArgsConstructor
public class RecipesService {

  private final RecipesRepository repository;

  public Stream<Recipe> findAll() {
    return repository
      .listAll()
      .stream();
  }

  public Optional<Recipe> findById(String id) {
    return repository
      .findByIdOptional(id);
  }

  @Transactional
  public void create(
    @Valid
    Recipe recipe
  ) {
    recipe.setLastEdited(OffsetDateTime.now());

    if (null == recipe.getImg()) {
      recipe.setImg("/recipe_pictures/default.jpg");
    }

    if (null == recipe.getDifficulty()) {
      recipe.setDifficulty(Difficulty.medium);
    }

    repository.persist(recipe);
  }
}
