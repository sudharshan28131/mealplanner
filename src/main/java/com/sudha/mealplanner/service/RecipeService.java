package com.sudha.mealplanner.service;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.entity.NutritionCategory;
import com.sudha.mealplanner.entity.Recipe;
import com.sudha.mealplanner.repository.IngredientRepository;
import com.sudha.mealplanner.repository.NutritionCategoryRepository;
import com.sudha.mealplanner.repository.RecipeRepository;
import com.sudha.mealplanner.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final NutritionCategoryRepository categoryRepository;
    private final IngredientRepository ingredientRepository;

    public RecipeService(
            RecipeRepository recipeRepository,
            NutritionCategoryRepository categoryRepository,
            IngredientRepository ingredientRepository) {

        this.recipeRepository = recipeRepository;
        this.categoryRepository = categoryRepository;
        this.ingredientRepository = ingredientRepository;
    }

    public List<Recipe> recommendRecipes(
            String category,
            String ingredient,
            BigDecimal budget) {

        NutritionCategory existingCategory =
        categoryRepository.findByNameIgnoreCase(category)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + category));

        Ingredient existingIngredient =
                ingredientRepository.findByNameIgnoreCase(ingredient)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Ingredient not found: " + ingredient));

        return recipeRepository.recommendRecipes(
                existingCategory.getName(),
                existingIngredient.getName(),
                budget
        );
    }
}