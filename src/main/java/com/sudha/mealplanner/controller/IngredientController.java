package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.repository.IngredientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    private final IngredientRepository repository;

    public IngredientController(IngredientRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Ingredient> getAllIngredients() {
        return repository.findAll();
    }
}
