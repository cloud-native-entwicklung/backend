package de.schulung.quarkus.recipes.persistence.hibernate;

import de.schulung.quarkus.recipes.domain.RecipesDao;
import de.schulung.quarkus.recipes.domain.model.Recipe;
import io.quarkus.arc.properties.IfBuildProperty;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Typed;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.stream.Stream;

@IfBuildProperty(
  name = "quarkus.hibernate-orm.active",
  stringValue = "true",
  enableIfMissing = true
)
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
