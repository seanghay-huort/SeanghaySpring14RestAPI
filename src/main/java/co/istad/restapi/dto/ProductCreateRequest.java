package co.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductCreateRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 1, max = 60)
        String name,

        @Size(max = 500, message = "Description is required")
        String description,

        @NotNull(message = "Price is required")
        @Positive
        BigDecimal price,

        @NotNull(message = "Quantity is required")
        @Positive
        Integer quantity,

        @NotNull(message = "Category ID is required")
        @Positive
        Integer categoryId,

        @NotNull(message = "isAvailable is required")
        Boolean isAvailable
) {
}

// DTO Naming Convention
// 1. Suffix with DTO e.g. ProductDTO
// 2. ResourceName + Action + DTO (Request/Response)
// e.g. ProductCreateRequest / ProductCreateResponse
