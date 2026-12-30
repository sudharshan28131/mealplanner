
package com.sudha.mealplanner.repository;

import com.sudha.mealplanner.entity.Ingredient;
import com.sudha.mealplanner.entity.NutritionCategory;
import com.sudha.mealplanner.entity.CategoryIngredient;
import com.sudha.mealplanner.entity.CategoryIngredientId;
import com.sudha.mealplanner.entity.Recipe;

import org.junit.jupiter.api.BeforeEach;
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
class RecipeRecommendationIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:16-alpine");

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private NutritionCategoryRepository categoryRepository;

    @Autowired
    private CategoryIngredientRepository categoryIngredientRepository;

    private Ingredient chicken;
    private Ingredient rice;

    @BeforeEach
    void setUp() {

        recipeRepository.deleteAll();
        categoryIngredientRepository.deleteAll();
        ingredientRepository.deleteAll();
        categoryRepository.deleteAll();

        NutritionCategory protein = new NutritionCategory();
        protein.setName("Protein");
        categoryRepository.save(protein);

        NutritionCategory carbohydrates = new NutritionCategory();
        carbohydrates.setName("Carbohydrates");
        categoryRepository.save(carbohydrates);

        chicken = new Ingredient();
        chicken.setName("Chicken");
        chicken = ingredientRepository.save(chicken);

        rice = new Ingredient();
        rice.setName("Rice");
        rice = ingredientRepository.save(rice);

        CategoryIngredient chickenProtein = new CategoryIngredient();
        chickenProtein.setId(new CategoryIngredientId(
                protein.getId(), chicken.getId()));
        chickenProtein.setCategory(protein);
        chickenProtein.setIngredient(chicken);
        categoryIngredientRepository.save(chickenProtein);

        CategoryIngredient riceCarbs = new CategoryIngredient();
        riceCarbs.setId(new CategoryIngredientId(
                carbohydrates.getId(), rice.getId()));
        riceCarbs.setCategory(carbohydrates);
        riceCarbs.setIngredient(rice);
        categoryIngredientRepository.save(riceCarbs);

        saveRecipe("Chicken Curry", chicken, "80", "35", "10", "100");
        saveRecipe("Chicken Tikka", chicken, "70", "40", "5", "120");
        saveRecipe("Expensive Chicken", chicken, "150", "50", "8", "100");
        saveRecipe("Rice Bowl", rice, "40", "5", "55", "25");
    }

    private void saveRecipe(
            String name,
            Ingredient ingredient,
            String cost,
            String protein,
            String carbs,
            String calcium) {

        Recipe recipe = new Recipe();
        recipe.setName(name);
        recipe.setMainIngredient(ingredient);
        recipe.setCostPerPerson(new BigDecimal(cost));
        recipe.setProteinPerPerson(new BigDecimal(protein));
        recipe.setCarbohydratesPerPerson(new BigDecimal(carbs));
        recipe.setCalciumPerPerson(new BigDecimal(calcium));

        recipeRepository.save(recipe);
    }

    @Test
    void shouldRecommendProteinRecipesWithinBudget() {

        var results = recipeRepository.recommendRecipes(
                "Protein",
                "Chicken",
                new BigDecimal("100")
        );

        assertEquals(2, results.size());
        assertEquals("Chicken Tikka", results.get(0).getName());
        assertEquals("Chicken Curry", results.get(1).getName());
    }

    @Test
    void shouldRecommendCarbohydrateRecipes() {

        var results = recipeRepository.recommendRecipes(
                "Carbohydrates",
                "Rice",
                new BigDecimal("100")
        );

        assertEquals(1, results.size());
        assertEquals("Rice Bowl", results.get(0).getName());
    }

    @Test
    void shouldExcludeRecipesAboveBudget() {

        var results = recipeRepository.recommendRecipes(
                "Protein",
                "Chicken",
                new BigDecimal("100")
        );

        assertTrue(results.stream()
                .noneMatch(recipe ->
                        recipe.getName().equals("Expensive Chicken")));
    }

    @Test
    void shouldSortProteinRecipesByProteinAmount() {

        var results = recipeRepository.recommendRecipes(
                "Protein",
                "Chicken",
                new BigDecimal("200")
        );

        assertEquals("Expensive Chicken", results.get(0).getName());
        assertEquals("Chicken Tikka", results.get(1).getName());
        assertEquals("Chicken Curry", results.get(2).getName());
    }
}
