package co.istad.restapi.mapper;

import co.istad.restapi.dto.CategoryResponse;
import co.istad.restapi.dto.ProductResponse;
import co.istad.restapi.model.Category;
import co.istad.restapi.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .category(toCategoryResponse(product.getCategory()))
                .isAvailable(product.getIsAvailable())
                .build();
    }

    public CategoryResponse toCategoryResponse(Category category) {
        if (category == null)
            return null;
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getIcon()
        );
    }
}
