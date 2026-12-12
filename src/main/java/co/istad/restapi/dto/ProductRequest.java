package co.istad.restapi.dto;

public record ProductRequest(
        String name,
        String description,
        Double price,
        Integer quantity
) {
}
