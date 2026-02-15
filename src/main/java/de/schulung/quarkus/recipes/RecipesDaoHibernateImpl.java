package de.schulung.quarkus.recipes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.stream.Stream;

@ApplicationScoped
@Typed(RecipesDao.class)
@RequiredArgsConstructor
public class RecipesDaoHibernateImpl implements RecipesDao {

  private final RecipesRepository repository;

  @Override
  public Stream<Recipe> findAll() {
    return repository
      .listAll()
      .stream();
  }

  @Override
  public Optional<Recipe> findById(String id) {
    return repository
      .findByIdOptional(id);
  }

  @Override
  @Transactional
  public void save(Recipe recipe) {
    repository
      .persist(recipe);
  }
}
