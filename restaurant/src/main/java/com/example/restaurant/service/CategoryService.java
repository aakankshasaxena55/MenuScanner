package com.example.restaurant.service;

import com.example.restaurant.dto.CategoryDTO;
import java.util.List;

public interface CategoryService {

    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryById(Long id);

    CategoryDTO addCategory(CategoryDTO dto);

    void deleteCategory(Long id);

}
