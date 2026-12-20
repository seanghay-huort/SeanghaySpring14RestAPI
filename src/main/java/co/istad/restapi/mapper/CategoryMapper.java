package co.istad.restapi.mapper;

import co.istad.restapi.dto.CategoryResponse;
import co.istad.restapi.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse toCategoryResponse(Category category);
}
