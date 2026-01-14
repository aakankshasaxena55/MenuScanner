package com.example.restaurant.service;

import com.example.restaurant.dto.MenuItemDTO;
import com.example.restaurant.mapper.MenuItemMapper;
import com.example.restaurant.model.Category;
import com.example.restaurant.model.MenuItem;
import com.example.restaurant.repository.CategoryRepository;
import com.example.restaurant.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService{

    private final MenuRepository menuRepository;
    private final MenuItemMapper mapper;
    private final CategoryRepository categoryRepository;

    public MenuServiceImpl(MenuRepository menuRepository, MenuItemMapper mapper, CategoryRepository categoryRepository) {
        this.menuRepository = menuRepository;
        this.mapper = mapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<MenuItemDTO> getAllItems() {
        return menuRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MenuItemDTO getItemById(Long id) {
        return menuRepository.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }

    @Override
    public MenuItemDTO addItem(MenuItemDTO dto) {
        MenuItem entity = mapper.toEntity(dto);

        //Find category by name
        Category category = categoryRepository.findByName(dto.getCategoryName())
                .orElseThrow(() -> new RuntimeException("Category Not Found: " + dto.getCategoryName()));
        entity.setCategory(category);

        return mapper.toDTO(menuRepository.save(mapper.toEntity(dto)));
    }

    @Override
    public void deleteItem(Long id) {
        menuRepository.deleteById(id);
    }

    public List<MenuItemDTO> getVisibleItems() {
        return menuRepository.findByVisibleTrue()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public void toggleVisibility(Long id, boolean visible)
    {
    }


}
