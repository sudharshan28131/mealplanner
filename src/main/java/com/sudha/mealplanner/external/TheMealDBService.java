
package com.sudha.mealplanner.external;

import tools.jackson.databind.JsonNode;

import com.sudha.mealplanner.dto.RecipeDetailResponse;
import com.sudha.mealplanner.dto.RecipeIngredientResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class TheMealDBService {

    private final RestClient restClient;

    @Value("${themealdb.base-url}")
    private String baseUrl;

    public TheMealDBService() {
        this.restClient = RestClient.create();
    }

    public RecipeDetailResponse getRecipeDetails(String mealId) {

        JsonNode response = restClient.get()
                .uri(baseUrl + "/lookup.php?i={id}", mealId)
                .retrieve()
                .body(JsonNode.class);

        if (response == null ||
                !response.has("meals") ||
                !response.get("meals").isArray() ||
                response.get("meals").isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Recipe not found in TheMealDB"
            );
        }

        JsonNode meal = response.get("meals").get(0);

        List<RecipeIngredientResponse> ingredients =
                new ArrayList<>();

        for (int i = 1; i <= 20; i++) {

            String ingredient = getText(meal, "strIngredient" + i);
            String measurement = getText(meal, "strMeasure" + i);

            if (ingredient != null && !ingredient.isBlank()) {

                ingredients.add(
                        new RecipeIngredientResponse(
                                ingredient,
                                measurement == null ? "" : measurement
                        )
                );
            }
        }

        return new RecipeDetailResponse(
                getText(meal, "idMeal"),
                getText(meal, "strMeal"),
                getText(meal, "strCategory"),
                getText(meal, "strArea"),
                getText(meal, "strInstructions"),
                getText(meal, "strMealThumb"),
                getText(meal, "strYoutube"),
                ingredients
        );
    }

    private String getText(JsonNode node, String field) {

        JsonNode value = node.get(field);

        if (value == null || value.isNull()) {
            return null;
        }

        return value.asString();
    }
}