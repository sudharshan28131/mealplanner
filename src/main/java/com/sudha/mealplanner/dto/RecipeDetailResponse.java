package com.sudha.mealplanner.dto;

import java.util.List;

public record RecipeDetailResponse(
        String externalId,
        String name,
        String category,
        String cuisine,
        String instructions,
        String imageUrl,
        String youtubeUrl,
        List<RecipeIngredientResponse> ingredients
) {
}