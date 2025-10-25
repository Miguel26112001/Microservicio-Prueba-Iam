package pe.edu.upc.iam.iam_platform.iam.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

@Embeddable
public record MemberId(@NotNull Long value) {
  public MemberId {
    if (value == null || value <= 0) {
      throw new IllegalArgumentException("Member ID cannot be null or negative.");
    }
  }
}
