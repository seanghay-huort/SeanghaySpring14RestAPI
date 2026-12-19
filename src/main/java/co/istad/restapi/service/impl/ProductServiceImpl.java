package co.istad.restapi.service.impl;

import co.istad.restapi.dto.CategoryResponse;
import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import co.istad.restapi.model.Category;
import co.istad.restapi.model.Product;
import co.istad.restapi.repository.CategoryRepository;
import co.istad.restapi.repository.ProductRepository;
import co.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponse create(ProductCreateRequest productCreateRequest) {
        // Validate category
        Category category = categoryRepository
                .findById(productCreateRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category with iD:" + productCreateRequest.categoryId() + " not found"));
        log.info("Found category: {}", category.getId());

        // Create product entity object
        Product product = new Product();
        product.setName(productCreateRequest.name());
        product.setDescription(productCreateRequest.description());
        product.setPrice(productCreateRequest.price());
        product.setQuantity(productCreateRequest.quantity());
        product.setIsAvailable(productCreateRequest.isAvailable());
        product.setCategory(category);

        //Invoke repository for saving product
        product = productRepository.save(product);
        log.info("Product is saved with id: {}", product.getId());

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .category(new CategoryResponse(category.getId(), category.getName(), category.getIcon()))
                .isAvailable(product.getIsAvailable())
                .build();
    }
}
