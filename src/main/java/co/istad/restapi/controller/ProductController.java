package co.istad.restapi.controller;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import co.istad.restapi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@Slf4j
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    //select all product
    @GetMapping
    public List<ProductResponse> findAll() {
        return productService.findAll();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductResponse create(
            @Valid
            @RequestBody
            ProductCreateRequest productCreateRequest
    ) {
        return productService.create(productCreateRequest);
    }

    @PutMapping("{id}")
    public void putProductById(@PathVariable Integer id) {
        log.info("Update product by id: {}", id);
    }

    @PatchMapping("{id}")
    public void patchProductById(@PathVariable Integer id) {
        log.info("Update partially product by id: {}", id);
    }

    @DeleteMapping("{id}")
    public void deleteProductById(@PathVariable Integer id) {
        log.info("Delete product by id: {}", id);
    }
}
