package com.example.restaurant.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuItemDTO {
    private Long id;
    private String name;
    private String description;
    private double price;
    private String categoryName;   // ✅ only expose category name


    //Constructors

    public MenuItemDTO() {
    }

    public MenuItemDTO(Long id, String name, String description, double price, String categoryName) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
