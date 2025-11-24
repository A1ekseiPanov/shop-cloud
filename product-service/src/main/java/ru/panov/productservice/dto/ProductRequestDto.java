package ru.panov.productservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductRequestDto(
        @NotNull(message = "{products.create.errors.title_is_null}")
        @Size(min = 3, max = 50, message = "{products.create.errors.title_size_is_invalid}")
        @NotBlank(message = "{products.create.errors.title_is_blank}")
        String title,

        @Size(max = 1000, message = "{products.create.errors.details_size_is_invalid}")
        String details,

        @Positive(message = "{products.create.errors.price_positive}")
        @NotNull(message = "{products.create.errors.price_is_null}")
        BigDecimal price
) {
}