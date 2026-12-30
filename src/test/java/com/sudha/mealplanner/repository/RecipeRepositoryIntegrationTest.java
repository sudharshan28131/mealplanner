package com.sudha.mealplanner.repository;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.entity.Recipe;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Testcontainers
class RecipeRepositoryIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:16-alpine");

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Test
    void shouldSaveAndRetrieveRecipeFromPostgres() {

        // Create an ingredient
        Ingredient ingredient = new Ingredient();
        ingredient.setName("Integration Chicken");

        Ingredient savedIngredient =
                ingredientRepository.saveAndFlush(ingredient);

        // Create a recipe
        Recipe recipe = new Recipe();
        recipe.setName("Integration Chicken Curry");
        recipe.setMainIngredient(savedIngredient);
        recipe.setCostPerPerson(new BigDecimal("80.00"));
        recipe.setProteinPerPerson(new BigDecimal("38.00"));
        recipe.setCarbohydratesPerPerson(new BigDecimal("5.00"));
        recipe.setCalciumPerPerson(new BigDecimal("110.00"));
        recipe.setExternalApiId("52772");

        Recipe savedRecipe = recipeRepository.saveAndFlush(recipe);

        // Retrieve the recipe from PostgreSQL
        Recipe retrievedRecipe = recipeRepository
                .findById(savedRecipe.getId())
                .orElseThrow();

        // Verify the database data
        assertEquals("Integration Chicken Curry", retrievedRecipe.getName());
        assertEquals("Integration Chicken",
                retrievedRecipe.getMainIngredient().getName());
        assertEquals(new BigDecimal("80.00"),
                retrievedRecipe.getCostPerPerson());
    }
}