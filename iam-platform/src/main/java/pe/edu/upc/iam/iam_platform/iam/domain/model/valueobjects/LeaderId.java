package pe.edu.upc.iam.iam_platform.iam.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

// Usamos un record de Java para crear un Value Object inmutable y conciso
@Embeddable
public record LeaderId(@NotNull Long value) {
   public LeaderId {
       if (value == null || value <= 0) {
           throw new IllegalArgumentException("Leader ID cannot be null or negative.");
       }
   }
}