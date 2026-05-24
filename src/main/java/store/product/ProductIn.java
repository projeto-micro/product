package store.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

@Builder
public record ProductIn(
    @NotBlank String name,
    @NotNull @PositiveOrZero BigDecimal price,
    @NotBlank String unit
) {
}
