package de.schulung.quarkus.recipes.persistence.hibernate;

import de.schulung.quarkus.recipes.domain.model.IngredientUnit;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class IngredientUnitConverter implements AttributeConverter<IngredientUnit, String> {

  @Override
  public String convertToDatabaseColumn(IngredientUnit attribute) {
    if (attribute == null) {
      return null;
    }
    return switch (attribute) {
      case pieces -> "pieces";
      case grams -> "grams";
      case kilograms -> "kilograms";
      case milliliters -> "milliliters";
      case liters -> "liters";
      case teaspoons -> "teaspoons";
      case tablespoons -> "tablespoons";
      case cups -> "cups";
      case cloves -> "cloves";
      case pinches -> "pinches";
      case packages -> "packages";
      case cans -> "cans";
      case bottles -> "bottles";
      case slices -> "slices";
      case sprigs -> "sprigs";
      case stalks -> "stalks";
      case cubes -> "cubes";
    };
  }

  @Override
  public IngredientUnit convertToEntityAttribute(String dbData) {
    if (dbData == null) {
      return null;
    }
    return switch (dbData) {
      case "pieces" -> IngredientUnit.pieces;
      case "grams" -> IngredientUnit.grams;
      case "kilograms" -> IngredientUnit.kilograms;
      case "milliliters" -> IngredientUnit.milliliters;
      case "liters" -> IngredientUnit.liters;
      case "teaspoons" -> IngredientUnit.teaspoons;
      case "tablespoons" -> IngredientUnit.tablespoons;
      case "cups" -> IngredientUnit.cups;
      case "cloves" -> IngredientUnit.cloves;
      case "pinches" -> IngredientUnit.pinches;
      case "packages" -> IngredientUnit.packages;
      case "cans" -> IngredientUnit.cans;
      case "bottles" -> IngredientUnit.bottles;
      case "slices" -> IngredientUnit.slices;
      case "sprigs" -> IngredientUnit.sprigs;
      case "stalks" -> IngredientUnit.stalks;
      case "cubes" -> IngredientUnit.cubes;
      default -> throw new IllegalArgumentException("Unknown ingredient unit: " + dbData);
    };
  }
}
