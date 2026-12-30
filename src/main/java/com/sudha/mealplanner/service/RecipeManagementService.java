package com.sudha.mealplanner.service;

import com.sudha.mealplanner.dto.RecipeManagementResponse;
import com.sudha.mealplanner.dto.RecipeRequest;
import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.entity.Recipe;
import com.sudha.mealplanner.repository.IngredientRepository;
import com.sudha.mealplanner.repository.RecipeRepository;
import com.sudha.mealplanner.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeManagementService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;

    public RecipeManagementService(
            RecipeRepository recipeRepository,
            IngredientRepository ingredientRepository) {

        this.recipeRepository = recipeRepository;
        this.ingredientRepository = ingredientRepository;
    }

    public List<RecipeManagementResponse> getAllRecipes() {
        return recipeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public RecipeManagementResponse getRecipeById(Long id) {

        Recipe recipe = findRecipe(id);

        return mapToResponse(recipe);
    }

    public RecipeManagementResponse createRecipe(RecipeRequest request) {

        Ingredient ingredient = ingredientRepository.findById(
                request.ingredientId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Ingredient not found")
        );

        Recipe recipe = new Recipe();

        updateRecipeFields(recipe, request, ingredient);

        Recipe savedRecipe = recipeRepository.save(recipe);

        return mapToResponse(savedRecipe);
    }

    public RecipeManagementResponse updateRecipe(
            Long id, RecipeRequest request) {

        Recipe recipe = findRecipe(id);

        Ingredient ingredient = ingredientRepository.findById(
                request.ingredientId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Ingredient not found")
        );

        updateRecipeFields(recipe, request, ingredient);

        Recipe updatedRecipe = recipeRepository.save(recipe);

        return mapToResponse(updatedRecipe);
    }

    public void deleteRecipe(Long id) {

        Recipe recipe = findRecipe(id);

        recipeRepository.delete(recipe);
    }

    private Recipe findRecipe(Long id) {

        return recipeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Recipe not found")
                );
    }

    private void updateRecipeFields(
            Recipe recipe,
            RecipeRequest request,
            Ingredient ingredient) {

        recipe.setName(request.name());
        recipe.setMainIngredient(ingredient);
        recipe.setCostPerPerson(request.costPerPerson());
        recipe.setProteinPerPerson(request.proteinPerPerson());
        recipe.setCarbohydratesPerPerson(request.carbohydratesPerPerson());
        recipe.setCalciumPerPerson(request.calciumPerPerson());
        recipe.setExternalApiId(request.externalApiId());
    }

    private RecipeManagementResponse mapToResponse(Recipe recipe) {

        return new RecipeManagementResponse(
                recipe.getId(),
                recipe.getName(),
                recipe.getMainIngredient().getName(),
                recipe.getCostPerPerson(),
                recipe.getProteinPerPerson(),
                recipe.getCarbohydratesPerPerson(),
                recipe.getCalciumPerPerson(),
                recipe.getExternalApiId()
        );
    }
}