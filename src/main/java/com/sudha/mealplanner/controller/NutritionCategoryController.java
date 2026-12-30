package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.entity.NutritionCategory;
import com.sudha.mealplanner.repository.NutritionCategoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class NutritionCategoryController {

    private final NutritionCategoryRepository repository;

    public NutritionCategoryController(NutritionCategoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<NutritionCategory> getAllCategories() {
        return repository.findAll();
    }
}
