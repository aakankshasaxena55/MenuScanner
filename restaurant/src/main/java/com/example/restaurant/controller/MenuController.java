package com.example.restaurant.controller;

import com.example.restaurant.dto.MenuItemDTO;
import com.example.restaurant.model.MenuItem;
import com.example.restaurant.service.MenuService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService){
        this.menuService = menuService;
    }

    @GetMapping
    public List<MenuItemDTO> getAllItem() {
        return menuService.getAllItems();
    }

    @GetMapping("/{id}")
    public MenuItemDTO getItemById(@PathVariable Long id){
        return menuService.getItemById(id);
    }
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public MenuItemDTO addItem(@RequestBody MenuItemDTO dto){
        return menuService.addItem(dto);
    }

    @PutMapping("/menu/{id}/visibility")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateVisibility(@PathVariable Long id, @RequestParam boolean visible) {
        menuService.toggleVisibility(id, visible);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id){
        menuService.deleteItem(id);
    }
    /*@GetMapping("/menu/item/{qrCode}")
    public ResponseEntity<MenuItemDTO> getMenuItemByQr(@PathVariable String qrCode) {
        MenuItemDTO item = menuService.findByQrCode(qrCode);
        return ResponseEntity.ok(item);
    }*/

}
