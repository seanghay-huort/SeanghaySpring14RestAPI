package co.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductCreateRequest(
        @NotBlank
        @Size(min = 1, max = 60)
        String name,

        @Size(max = 500)
        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @NotNull
        @Positive
        Integer quantity,

        @NotNull
        @Positive
        Integer categoryId,

        @NotNull
        Boolean isAvailable
) {
}

// DTO Naming Convention
// 1. Suffix with DTO e.g. ProductDTO
// 2. ResourceName + Action + DTO (Request/Response)
// e.g. ProductCreateRequest / ProductCreateResponse
