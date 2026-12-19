package co.istad.restapi.service;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;

public interface ProductService {
    ProductResponse create(ProductCreateRequest productCreateRequest);
}
