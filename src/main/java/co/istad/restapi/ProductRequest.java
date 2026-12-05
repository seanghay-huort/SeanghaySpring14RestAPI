package co.istad.restapi;

public record ProductRequest(
        String name,
        String description,
        Double price,
        Integer quantity
) {
}
