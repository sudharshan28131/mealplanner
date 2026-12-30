package com.sudha.mealplanner.service;

import com.sudha.mealplanner.dto.RecipeManagementResponse;
import com.sudha.mealplanner.dto.RecipeRequest;
import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.entity.Recipe;
import com.sudha.mealplanner.exception.ResourceNotFoundException;
import com.sudha.mealplanner.repository.IngredientRepository;
import com.sudha.mealplanner.repository.RecipeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipeManagementServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private IngredientRepository ingredientRepository;

    @InjectMocks
    private RecipeManagementService recipeManagementService;

    private Ingredient ingredient;
    private Recipe recipe;
    private RecipeRequest request;

    @BeforeEach
    void setUp() {
        ingredient = new Ingredient();
        ingredient.setId(1L);
        ingredient.setName("Chicken");

        request = new RecipeRequest(
                "Grilled Chicken",
                1L,
                new BigDecimal("80.00"),
                new BigDecimal("38.00"),
                new BigDecimal("5.00"),
                new BigDecimal("110.00"),
                "52772"
        );

        recipe = new Recipe();
        recipe.setId(1L);
        recipe.setName("Grilled Chicken");
        recipe.setMainIngredient(ingredient);
        recipe.setCostPerPerson(new BigDecimal("80.00"));
        recipe.setProteinPerPerson(new BigDecimal("38.00"));
        recipe.setCarbohydratesPerPerson(new BigDecimal("5.00"));
        recipe.setCalciumPerPerson(new BigDecimal("110.00"));
        recipe.setExternalApiId("52772");
    }

    @Test
    void getAllRecipes_shouldReturnRecipes() {
        when(recipeRepository.findAll()).thenReturn(List.of(recipe));

        List<RecipeManagementResponse> result =
                recipeManagementService.getAllRecipes();

        assertEquals(1, result.size());
        assertEquals("Grilled Chicken", result.get(0).name());
        assertEquals("Chicken", result.get(0).mainIngredient());

        verify(recipeRepository).findAll();
    }

    @Test
    void getRecipeById_shouldReturnRecipe() {
        when(recipeRepository.findById(1L))
                .thenReturn(Optional.of(recipe));

        RecipeManagementResponse result =
                recipeManagementService.getRecipeById(1L);

        assertEquals("Grilled Chicken", result.name());
        assertEquals(1L, result.id());
    }

    @Test
    void getRecipeById_shouldThrowExceptionWhenNotFound() {
        when(recipeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> recipeManagementService.getRecipeById(99L)
        );
    }

    @Test
    void createRecipe_shouldSaveAndReturnRecipe() {
        when(ingredientRepository.findById(1L))
                .thenReturn(Optional.of(ingredient));

        when(recipeRepository.save(any(Recipe.class)))
                .thenAnswer(invocation -> {
                    Recipe saved = invocation.getArgument(0);
                    saved.setId(1L);
                    return saved;
                });

        RecipeManagementResponse result =
                recipeManagementService.createRecipe(request);

        assertEquals("Grilled Chicken", result.name());
        assertEquals("Chicken", result.mainIngredient());
        assertEquals(1L, result.id());

        verify(recipeRepository).save(any(Recipe.class));
    }

    @Test
    void createRecipe_shouldThrowExceptionWhenIngredientNotFound() {
        when(ingredientRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> recipeManagementService.createRecipe(request)
        );

        verify(recipeRepository, never()).save(any(Recipe.class));
    }

    @Test
    void updateRecipe_shouldUpdateExistingRecipe() {
        when(recipeRepository.findById(1L))
                .thenReturn(Optional.of(recipe));

        when(ingredientRepository.findById(1L))
                .thenReturn(Optional.of(ingredient));

        when(recipeRepository.save(any(Recipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RecipeManagementResponse result =
                recipeManagementService.updateRecipe(1L, request);

        assertEquals("Grilled Chicken", result.name());
        assertEquals(new BigDecimal("80.00"), result.costPerPerson());
    }

    @Test
    void deleteRecipe_shouldDeleteExistingRecipe() {
        when(recipeRepository.findById(1L))
                .thenReturn(Optional.of(recipe));

        recipeManagementService.deleteRecipe(1L);

        verify(recipeRepository).delete(recipe);
    }

    @Test
    void deleteRecipe_shouldThrowExceptionWhenNotFound() {
        when(recipeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> recipeManagementService.deleteRecipe(99L)
        );

        verify(recipeRepository, never()).delete(any(Recipe.class));
    }
}