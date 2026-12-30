package com.sudha.mealplanner.service;

import com.sudha.mealplanner.dto.RecipeDetailResponse;
import com.sudha.mealplanner.entity.Recipe;
import com.sudha.mealplanner.external.TheMealDBService;
import com.sudha.mealplanner.repository.RecipeRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RecipeDetailService {

    private final RecipeRepository recipeRepository;
    private final TheMealDBService mealDBService;

    public RecipeDetailService(
            RecipeRepository recipeRepository,
            TheMealDBService mealDBService) {

        this.recipeRepository = recipeRepository;
        this.mealDBService = mealDBService;
    }

    public RecipeDetailResponse getRecipeDetails(Long recipeId) {

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Recipe not found in database"
                ));

        String externalId = recipe.getExternalApiId();

        if (externalId == null || externalId.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "External recipe ID is not available"
            );
        }

        return mealDBService.getRecipeDetails(externalId);
    }
}