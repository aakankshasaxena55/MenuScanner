package com.example.restaurant.mapper;

import com.example.restaurant.dto.MenuItemDTO;
import com.example.restaurant.model.MenuItem;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
//- componentModel = "spring" → makes the mapper a Spring Bean, so you can inject it.
//MapStruct generates the implementation automatically during build.
public interface MenuItemMapper {

    MenuItemMapper INSTANCE = Mappers.getMapper(MenuItemMapper.class);

    // Map category.name → categoryName in DTO
    @Mapping(source = "category.name", target = "categoryName")
    MenuItemDTO toDTO(MenuItem entity);

    // Map categoryName back to Category (optional, usually handled in service)
    @Mapping(target = "category", ignore = true) // handled manually in service
    MenuItem toEntity(MenuItemDTO dto);


}
