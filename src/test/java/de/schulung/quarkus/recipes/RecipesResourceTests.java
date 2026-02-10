package de.schulung.quarkus.recipes;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class RecipesResourceTests {

  // --- Content Negotiation ---

  @Test
  void shouldReturn406WhenAcceptIsNotJsonOnGetAll() {
    given()
      .accept(ContentType.XML)
      .when().get("/recipes")
      .then()
      .statusCode(406);
  }

  @Test
  void shouldReturn406WhenAcceptIsNotJsonOnGetSingle() {
    given()
      .accept(ContentType.XML)
      .when().get("/recipes/some-id")
      .then()
      .statusCode(406);
  }

  @Test
  void shouldReturn415WhenContentTypeIsNotJsonOnPost() {
    given()
      .contentType(ContentType.XML)
      .body("<recipe/>")
      .when().post("/recipes")
      .then()
      .statusCode(415);
  }

  @Test
  void shouldReturn406WhenAcceptIsNotJsonOnPost() {
    given()
      .contentType(ContentType.JSON)
      .accept(ContentType.XML)
      .body("""
            {
              "name": "Valid Recipe",
              "servings": 4,
              "duration": 30,
              "difficulty": "easy",
              "ingredients": [
                {"unit": "pieces", "quantity": 2.0, "name": "Tomato"}
              ],
              "preparation": "Cook it."
            }
        """)
      .when().post("/recipes")
      .then()
      .statusCode(406);
  }

  // --- GET /recipes ---

  @Test
  void shouldReturnAListWhenGettingAllRecipes() {
    given()
      .when().get("/recipes")
      .then()
      .statusCode(200)
      .body("$", instanceOf(List.class));
  }

  // --- POST /recipes + GET /recipes/{id} ---

  @Test
  void shouldCreateRecipeAndBeRetrievableViaLocation() {
    final var recipeJson = """
      {
        "name": "Tomato Soup",
        "img": "/my-image",
        "servings": 4,
        "duration": 30,
        "difficulty": "easy",
        "ingredients": [
          { "unit": "pieces", "quantity": 2.0, "name": "Tomato" }
        ],
        "preparation": "Boil tomatoes."
      }
      """;

    final var response = given()
      .contentType(ContentType.JSON)
      .body(recipeJson)
      .when().post("/recipes")
      .then()
      .statusCode(201)
      .body("id", notNullValue())
      .body("name", is("Tomato Soup"))
      .body("img", is("/my-image"))
      .body("servings", is(4))
      .body("duration", is(30))
      .body("difficulty", is("easy"))
      .body("lastEdited", notNullValue())
      .body("ingredients", hasSize(1))
      .body("ingredients[0].unit", is("pieces"))
      .body("ingredients[0].quantity", is(2.0f))
      .body("ingredients[0].name", is("Tomato"))
      .body("preparation", is("Boil tomatoes."))
      .extract().response();

    final var id = response.path("id").toString();
    final var location = response.header("Location");

    assertThat(location, endsWith("/recipes/" + id));

    given()
      .when().get(location)
      .then()
      .statusCode(200)
      .body("id", is(id))
      .body("name", is("Tomato Soup"))
      .body("img", is("/my-image"))
      .body("servings", is(4))
      .body("duration", is(30))
      .body("difficulty", is("easy"))
      .body("lastEdited", notNullValue())
      .body("ingredients", hasSize(1))
      .body("ingredients[0].unit", is("pieces"))
      .body("ingredients[0].quantity", is(2.0f))
      .body("ingredients[0].name", is("Tomato"))
      .body("preparation", is("Boil tomatoes."));
  }

  @Test
  void shouldContainCreatedRecipeInAllRecipesList() {
    final var recipeJson = """
      {
        "name": "List Check Soup",
        "img": null,
        "servings": 2,
        "duration": 10,
        "difficulty": "easy",
        "ingredients": [
          { "unit": "pieces", "quantity": 1.0, "name": "Tomato" }
        ],
        "preparation": "Mix and heat."
      }
      """;

    final var createdId = given()
      .contentType(ContentType.JSON)
      .body(recipeJson)
      .when().post("/recipes")
      .then()
      .statusCode(201)
      .extract()
      .path("id").toString();

    given()
      .when().get("/recipes")
      .then()
      .statusCode(200)
      .body("id", hasItem(createdId));
  }

  // --- POST /recipes default values ---

  @Test
  void shouldApplyDefaultImgWhenNotProvided() {
    final var recipeJson = """
      {
        "name": "No Image Recipe",
        "servings": 2,
        "duration": 15,
        "difficulty": "easy",
        "ingredients": [
          { "unit": "pieces", "quantity": 1.0, "name": "Tomato" }
        ],
        "preparation": "Cook it."
      }
      """;

    final var location = given()
      .contentType(ContentType.JSON)
      .body(recipeJson)
      .when().post("/recipes")
      .then()
      .statusCode(201)
      .body("img", is("/recipe_pictures/default.jpg"))
      .extract().header("Location");

    given()
      .when().get(location)
      .then()
      .statusCode(200)
      .body("img", is("/recipe_pictures/default.jpg"));
  }

  @Test
  void shouldApplyDefaultDifficultyWhenNotProvided() {
    final var recipeJson = """
      {
        "name": "No Difficulty Recipe",
        "servings": 2,
        "duration": 15,
        "ingredients": [
          { "unit": "pieces", "quantity": 1.0, "name": "Tomato" }
        ],
        "preparation": "Cook it."
      }
      """;

    final var location = given()
      .contentType(ContentType.JSON)
      .body(recipeJson)
      .when().post("/recipes")
      .then()
      .statusCode(201)
      .body("difficulty", is("medium"))
      .extract().header("Location");

    given()
      .when().get(location)
      .then()
      .statusCode(200)
      .body("difficulty", is("medium"));
  }

  static Stream<Arguments> invalidRecipeRequests() {
    return Stream.of(
      Arguments.of(
        "unknown property",
        """
          {
            "name": "Test Recipe",
            "servings": 4,
            "duration": 30,
            "difficulty": "easy",
            "ingredients": [
              {"unit": "pieces", "quantity": 2.0, "name": "Tomato"}
            ],
            "preparation": "Cook it.",
            "unknownProperty": "should not be accepted"
          }
          """
      ),
      Arguments.of(
        "read-only id",
        """
          {
            "id": "client-provided-id",
            "name": "Test Recipe",
            "servings": 4,
            "duration": 30,
            "difficulty": "easy",
            "ingredients": [
              {"unit": "pieces", "quantity": 2.0, "name": "Tomato"}
            ],
            "preparation": "Cook it."
          }
          """
      ),
      Arguments.of(
        "read-only lastEdited",
        """
          {
            "id": "client-provided-id",
            "name": "Test Recipe",
            "servings": 4,
            "duration": 30,
            "difficulty": "easy",
            "lastEdited": "2021-01-01T00:00:00Z",
            "ingredients": [
              {"unit": "pieces", "quantity": 2.0, "name": "Tomato"}
            ],
            "preparation": "Cook it."
          }
          """
      )
    );
  }

  @ParameterizedTest(name = "try to create invalid recipe - {0}")
  @MethodSource("invalidRecipeRequests")
  void shouldReturn400WhenCreatingRecipeWithInvalidData(String description, String json) {
    given()
      .contentType(ContentType.JSON)
      .body(json)
      .when().post("/recipes")
      .then()
      .statusCode(400);
  }

  // --- GET /recipes/{id} error cases ---

  @Test
  void shouldReturn404WhenRecipeDoesNotExist() {
    given()
      .when().get("/recipes/non-existent-id")
      .then()
      .statusCode(404);
  }

}
