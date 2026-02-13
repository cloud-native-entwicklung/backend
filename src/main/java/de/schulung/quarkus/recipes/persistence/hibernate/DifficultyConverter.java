package de.schulung.quarkus.recipes.persistence.hibernate;

import de.schulung.quarkus.recipes.domain.model.Difficulty;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DifficultyConverter implements AttributeConverter<Difficulty, String> {

  @Override
  public String convertToDatabaseColumn(Difficulty attribute) {
    if (attribute == null) {
      return null;
    }
    return switch (attribute) {
      case easy -> "easy";
      case medium -> "medium";
      case hard -> "hard";
    };
  }

  @Override
  public Difficulty convertToEntityAttribute(String dbData) {
    if (dbData == null) {
      return null;
    }
    return switch (dbData) {
      case "easy" -> Difficulty.easy;
      case "medium" -> Difficulty.medium;
      case "hard" -> Difficulty.hard;
      default -> throw new IllegalArgumentException("Unknown difficulty: " + dbData);
    };
  }
}
