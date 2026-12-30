package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.dto.RecipeResponse;
import com.sudha.mealplanner.entity.Recipe;
import com.sudha.mealplanner.service.RecipeService;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@Validated
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping("/recommend")
    public List<RecipeResponse> recommendRecipes(
            @RequestParam @NotBlank String category,
            @RequestParam @NotBlank String ingredient,
            @RequestParam @DecimalMin("0.01") BigDecimal budget,
            @RequestParam @Min(1) Integer servings) {

        List<Recipe> recipes = recipeService.recommendRecipes(
                category,
                ingredient,
                budget
        );

        return recipes.stream()
                .map(recipe -> new RecipeResponse(
                        recipe.getName(),
                        recipe.getMainIngredient().getName(),
                        recipe.getCostPerPerson(),
                        recipe.getProteinPerPerson(),
                        servings,
                        budget
                ))
                .toList();
    }
}