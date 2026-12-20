package co.istad.restapi.service.impl;

import co.istad.restapi.controller.ProductController;
import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import co.istad.restapi.mapper.ProductMapper;
import co.istad.restapi.model.Category;
import co.istad.restapi.model.Product;
import co.istad.restapi.repository.CategoryRepository;
import co.istad.restapi.repository.ProductRepository;
import co.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public void deleteById(Integer id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        productRepository.delete(product);
    }

    @Override
    public ProductResponse findById(Integer id) {
        return productRepository.findById(id)
                .map(productMapper::toProductResponse)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Product not Found"
                        ));
    }

    @Override
    public Page<ProductResponse> findAllByPagination(int pageNumber, int pageSize) {
        if (pageNumber < 0 || pageSize < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid page number or page size");
        }

        Sort sortByName = Sort.by(Sort.Direction.DESC, "id", "name");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortByName);
        Page<Product> productPage = productRepository.findAll(pageable);

        return productPage.map(productMapper::toProductResponse);
    }

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Override
    public ProductResponse create(ProductCreateRequest productCreateRequest) {
        // Validate category
        Category category = categoryRepository
                .findById(productCreateRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category with iD:" + productCreateRequest.categoryId() + " not found"));
        log.info("Found category: {}", category.getId());

        // Create product entity object
        Product product = productMapper.toProduct(productCreateRequest, category);

        //Invoke repository for saving product
        product = productRepository.save(product);
        log.info("Product is saved with id: {}", product.getId());

        return productMapper.toProductResponse(product);
    }

}
