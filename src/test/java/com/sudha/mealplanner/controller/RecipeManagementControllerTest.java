package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.dto.RecipeManagementResponse;
import com.sudha.mealplanner.dto.RecipeRequest;
import com.sudha.mealplanner.exception.GlobalExceptionHandler;
import com.sudha.mealplanner.exception.ResourceNotFoundException;
import com.sudha.mealplanner.service.RecipeManagementService;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(RecipeManagementController.class)
@Import({
    GlobalExceptionHandler.class,
    RecipeManagementControllerTest.TestConfig.class
})
class RecipeManagementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RecipeManagementService recipeManagementService;

    @BeforeEach
    void clearMockInvocations() {
    clearInvocations(recipeManagementService);
}

    @TestConfiguration
    static class TestConfig {
        @Bean
        RecipeManagementService recipeManagementService() {
            return mock(RecipeManagementService.class);
        }
    }

    private RecipeManagementResponse sampleResponse() {
        return new RecipeManagementResponse(
                1L,
                "Grilled Chicken",
                "Chicken",
                new BigDecimal("80.00"),
                new BigDecimal("38.00"),
                new BigDecimal("5.00"),
                new BigDecimal("110.00"),
                "52772"
        );
    }

    private String validJson() {
        return """
                {
                    "name": "Grilled Chicken",
                    "ingredientId": 1,
                    "costPerPerson": 80.00,
                    "proteinPerPerson": 38.00,
                    "carbohydratesPerPerson": 5.00,
                    "calciumPerPerson": 110.00,
                    "externalApiId": "52772"
                }
                """;
    }

    @Test
    void getAllRecipes_shouldReturn200() throws Exception {
        when(recipeManagementService.getAllRecipes())
                .thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Grilled Chicken"));
    }

    @Test
    void getRecipeById_shouldReturn200() throws Exception {
        when(recipeManagementService.getRecipeById(1L))
                .thenReturn(sampleResponse());

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Grilled Chicken"));
    }

    @Test
    void getRecipeById_shouldReturn404WhenNotFound() throws Exception {
        when(recipeManagementService.getRecipeById(99L))
                .thenThrow(new ResourceNotFoundException("Recipe not found"));

        mockMvc.perform(get("/api/recipes/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Recipe not found"));
    }

    @Test
    void createRecipe_shouldReturn201() throws Exception {
        when(recipeManagementService.createRecipe(any(RecipeRequest.class)))
                .thenReturn(sampleResponse());

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Grilled Chicken"));
    }

    @Test
    void createRecipe_shouldReturn400ForInvalidRequest() throws Exception {
        String invalidJson = """
                {
                    "name": "",
                    "ingredientId": null,
                    "costPerPerson": -10,
                    "proteinPerPerson": 35,
                    "carbohydratesPerPerson": 4,
                    "calciumPerPerson": 100,
                    "externalApiId": null
                }
                """;

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.ingredientId").exists())
                .andExpect(jsonPath("$.costPerPerson").exists());

        verify(recipeManagementService, never())
                .createRecipe(any(RecipeRequest.class));
    }

    @Test
    void updateRecipe_shouldReturn200() throws Exception {
        when(recipeManagementService.updateRecipe(eq(1L), any(RecipeRequest.class)))
                .thenReturn(sampleResponse());

        mockMvc.perform(put("/api/recipes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Grilled Chicken"));
    }

    @Test
    void deleteRecipe_shouldReturn204() throws Exception {
        doNothing().when(recipeManagementService).deleteRecipe(1L);

        mockMvc.perform(delete("/api/recipes/1"))
                .andExpect(status().isNoContent());

        verify(recipeManagementService).deleteRecipe(1L);
    }
}