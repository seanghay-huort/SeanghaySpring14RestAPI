package co.istad.restapi.service;

import co.istad.restapi.dto.ProductRequest;

public interface ProductService {
    void create(ProductRequest productRequest);
}
