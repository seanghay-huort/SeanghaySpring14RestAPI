package co.istad.restapi.mapper;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import co.istad.restapi.model.Category;
import co.istad.restapi.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
// componentModel = "spring" => Mark annotation @Componet with Impl Class
public interface ProductMapper {

    // Source Type => Parameter
    // Target Type => Return Type
    ProductResponse toProductResponse(Product product);

    @Mapping(target = "category.id", source = "categoryId")
    Product toProduct(ProductCreateRequest productCreateRequest);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "name", source = "productCreateRequest.name")
    @Mapping(target = "category", source = "category")
    Product toProduct(ProductCreateRequest productCreateRequest, Category category);

    // -> mean ignore mapping field name
//    @Mapping(target = "name", ignore = true)
}
