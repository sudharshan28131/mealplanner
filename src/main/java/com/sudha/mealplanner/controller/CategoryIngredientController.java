package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.repository.CategoryIngredientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryIngredientController {

    private final CategoryIngredientRepository repository;

    public CategoryIngredientController(
            CategoryIngredientRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{categoryId}/ingredients")
    public List<Ingredient> getIngredientsByCategory(
            @PathVariable Long categoryId) {

        return repository.findIngredientsByCategoryId(categoryId);
    }
}