package com.example.restaurant.repository;

import com.example.restaurant.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Custom finder method
    Optional<Category> findByName(String name);

}
