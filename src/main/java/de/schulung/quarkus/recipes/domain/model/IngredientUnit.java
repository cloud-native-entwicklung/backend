package de.schulung.quarkus.recipes.domain.model;

/**
 * Units for portions of ingredients.
 */
public enum IngredientUnit {
  /**
   * Generic unit for items like eggs or tomatoes.
   */
  pieces,
  /**
   * Weight in grams (g).
   */
  grams,
  /**
   * Weight in kilograms (kg).
   */
  kilograms,
  /**
   * Volume in milliliters (ml).
   */
  milliliters,
  /**
   * Volume in liters (l).
   */
  liters,
  /**
   * Small spoon (TL/Teelöffel).
   */
  teaspoons,
  /**
   * Large spoon (EL/Esslöffel).
   */
  tablespoons,
  /**
   * Standard cup volume.
   */
  cups,
  /**
   * For garlic cloves.
   */
  cloves,
  /**
   * Very small amount (Prise).
   */
  pinches,
  /**
   * For pre-packaged items like baking powder.
   */
  packages,
  /**
   * For canned goods.
   */
  cans,
  /**
   * For bottled liquids.
   */
  bottles,
  /**
   * For items like bread or ham.
   */
  slices,
  /**
   * For herbs like rosemary.
   */
  sprigs,
  /**
   * For items like celery.
   */
  stalks,
  /**
   * For items in cube form, e.g., fresh yeast or bouillon cubes.
   */
  cubes
}
