package com.example.restaurant.service;

import com.example.restaurant.dto.MenuItemDTO;
import com.example.restaurant.model.MenuItem;

import java.util.List;

public interface MenuService {

    List<MenuItemDTO> getAllItems();
    MenuItemDTO getItemById(Long id);
    MenuItemDTO addItem(MenuItemDTO item);
    void deleteItem(Long id);

    List<MenuItemDTO> getVisibleItems();
    public void toggleVisibility(Long id, boolean visible);
}
