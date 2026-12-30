package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.dto.RecipeDetailResponse;
import com.sudha.mealplanner.external.TheMealDBService;
import com.sudha.mealplanner.service.RecipeDetailService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recipes")
public class RecipeDetailController {

    private final TheMealDBService mealDBService;
    private final RecipeDetailService recipeDetailService;

    public RecipeDetailController(
            TheMealDBService mealDBService,
            RecipeDetailService recipeDetailService) {

        this.mealDBService = mealDBService;
        this.recipeDetailService = recipeDetailService;
    }

    // Direct external API testing
    @GetMapping("/external/{mealId}")
    public RecipeDetailResponse getExternalRecipe(
            @PathVariable String mealId) {

        return mealDBService.getRecipeDetails(mealId);
    }

    // Fetch recipe using our own database ID
    @GetMapping("/{recipeId}/details")
    public RecipeDetailResponse getRecipeDetails(
            @PathVariable Long recipeId) {

        return recipeDetailService.getRecipeDetails(recipeId);
    }
}