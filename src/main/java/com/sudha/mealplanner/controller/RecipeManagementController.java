package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.dto.RecipeManagementResponse;
import com.sudha.mealplanner.dto.RecipeRequest;
import com.sudha.mealplanner.service.RecipeManagementService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeManagementController {

    private final RecipeManagementService recipeManagementService;

    public RecipeManagementController(
            RecipeManagementService recipeManagementService) {

        this.recipeManagementService = recipeManagementService;
    }

    @GetMapping
    public List<RecipeManagementResponse> getAllRecipes() {
        return recipeManagementService.getAllRecipes();
    }

    @GetMapping("/{id}")
    public RecipeManagementResponse getRecipeById(
            @PathVariable Long id) {

        return recipeManagementService.getRecipeById(id);
    }

    @PostMapping
    public ResponseEntity<RecipeManagementResponse> createRecipe(
            @Valid @RequestBody RecipeRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(recipeManagementService.createRecipe(request));
    }

    @PutMapping("/{id}")
    public RecipeManagementResponse updateRecipe(
            @PathVariable Long id,
            @Valid @RequestBody RecipeRequest request) {

        return recipeManagementService.updateRecipe(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(
            @PathVariable Long id) {

        recipeManagementService.deleteRecipe(id);

        return ResponseEntity.noContent().build();
    }
}