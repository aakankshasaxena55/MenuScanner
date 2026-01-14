package com.example.restaurant.service;

import com.example.restaurant.dto.CategoryDTO;
import com.example.restaurant.mapper.CategoryMapper;
import com.example.restaurant.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper mapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }

    @Override
    public CategoryDTO addCategory(CategoryDTO dto) {
        return mapper.toDTO(categoryRepository.save(mapper.toEntity(dto)));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
