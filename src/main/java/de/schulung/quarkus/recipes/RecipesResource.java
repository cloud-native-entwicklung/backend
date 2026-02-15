package de.schulung.quarkus.recipes;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Path("/recipes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RecipesResource {

  private final Map<String, Recipe> recipes = new ConcurrentHashMap<>();

  @GET
  public Collection<Recipe> getAllRecipes() {
    return recipes.values();
  }

  @POST
  public Response createRecipe(
    @Valid
    Recipe recipe,
    @Context
    UriInfo uriInfo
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
    final var location = uriInfo
      .getAbsolutePathBuilder()
      .path(id)
      .build();
    return Response
      .created(location)
      .entity(recipe)
      .build();
  }

  @GET
  @Path("/{id}")
  public Recipe getRecipe(
    @PathParam("id")
    String id
  ) {
    final var recipe = recipes.get(id);
    if (recipe == null) {
      throw new NotFoundException();
    }
    return recipe;
  }
}
