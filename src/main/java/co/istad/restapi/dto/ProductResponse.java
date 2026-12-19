package co.istad.restapi.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        CategoryResponse category,
        Boolean isAvailable
) {
}
