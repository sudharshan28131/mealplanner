package com.sudha.mealplanner.controller;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.repository.IngredientRepository;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
@Testcontainers
class RecipeApiIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:16-alpine");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Test
    void shouldCompleteRecipeCrudThroughApi() throws Exception {

        // 1. Create ingredient in PostgreSQL
        Ingredient ingredient = new Ingredient();
        ingredient.setName("API Test Chicken");

        Ingredient savedIngredient =
                ingredientRepository.saveAndFlush(ingredient);

        // 2. Prepare recipe request
        String requestBody = """
                {
                    "name": "API Test Chicken Curry",
                    "ingredientId": %d,
                    "costPerPerson": 80.00,
                    "proteinPerPerson": 38.00,
                    "carbohydratesPerPerson": 5.00,
                    "calciumPerPerson": 110.00,
                    "externalApiId": "52772"
                }
                """.formatted(savedIngredient.getId());

        // 3. POST - Create recipe
        MvcResult createResult = mockMvc.perform(
                        post("/api/recipes")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(requestBody)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name")
                        .value("API Test Chicken Curry"))
                .andReturn();

        String createResponse = createResult
                .getResponse()
                .getContentAsString();

        Matcher matcher = Pattern.compile(
                "\"id\"\\s*:\\s*(\\d+)"
        ).matcher(createResponse);

        assertTrue(matcher.find(), "Recipe ID should be returned");

        String recipeId = matcher.group(1);

        // 4. GET - Retrieve recipe
        mockMvc.perform(get("/api/recipes/" + recipeId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("API Test Chicken Curry"));

        // 5. PUT - Update recipe
        String updateBody = requestBody.replace(
                "API Test Chicken Curry",
                "Updated API Chicken Curry"
        );

        mockMvc.perform(
                        put("/api/recipes/" + recipeId)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(updateBody)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Updated API Chicken Curry"));

        // 6. DELETE - Delete recipe
        mockMvc.perform(delete("/api/recipes/" + recipeId))
                .andExpect(status().isNoContent());

        // 7. Verify deleted recipe returns 404
        mockMvc.perform(get("/api/recipes/" + recipeId))
                .andExpect(status().isNotFound());
    }
}