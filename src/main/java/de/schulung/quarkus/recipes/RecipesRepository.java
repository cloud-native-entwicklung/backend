package de.schulung.quarkus.recipes;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RecipesRepository
  implements PanacheRepositoryBase<Recipe, String> {
}
