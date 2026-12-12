package co.istad.restapi.controller;

import co.istad.restapi.dto.ProductRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@Slf4j
public class ProductController {

    //select all product
    @GetMapping
    public void selectAllProducts() {
        log.info("Select All Products");
    }

//    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<?> createNewProducts(
            @RequestBody
            ProductRequest productRequest
    ) {
        log.info("Create New Product with data: {}", productRequest);
        if (productRequest.price() > 10000) {
            return new ResponseEntity<>("Price Cannot Bigger than 10000", HttpStatus.INTERNAL_SERVER_ERROR);
        } else if (productRequest.price() < 0) {
            return new ResponseEntity<>("Price cannot less than 0", HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>("You create a new product", HttpStatus.CREATED);
        }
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
