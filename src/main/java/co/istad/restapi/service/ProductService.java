package co.istad.restapi.service;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse create(ProductCreateRequest productCreateRequest);
}
