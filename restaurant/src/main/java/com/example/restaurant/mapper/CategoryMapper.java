package com.example.restaurant.mapper;

import com.example.restaurant.dto.CategoryDTO;
import com.example.restaurant.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDTO toDTO(Category entity);
    Category toEntity(CategoryDTO dto);

}
