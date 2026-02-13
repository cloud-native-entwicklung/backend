package de.schulung.quarkus.recipes.boundary;

import de.schulung.quarkus.recipes.domain.RecipesService;
import de.schulung.quarkus.recipes.domain.model.Recipe;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Path("/recipes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
public class RecipesResource {

  private final RecipesService service;

  @GET
  public Collection<Recipe> getAllRecipes() {
    return service
      .findAll()
      .toList();
  }

  @POST
  public Response createRecipe(
    @Valid
    Recipe recipe,
    @Context
    UriInfo uriInfo
  ) {
    service.
      create(recipe);
    final var location = uriInfo
      .getAbsolutePathBuilder()
      .path(recipe.getId())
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
    return service
      .findById(id)
      .orElseThrow(NotFoundException::new);
  }
}
