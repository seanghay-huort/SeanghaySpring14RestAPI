package co.istad.restapi.service;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    Page<ProductResponse> findAllByPagination(int pageNumber, int pageSize);

    ProductResponse findById(Integer id);

    void deleteById(Integer id);

    List<ProductResponse> findAll();

    ProductResponse create(ProductCreateRequest productCreateRequest);
}
