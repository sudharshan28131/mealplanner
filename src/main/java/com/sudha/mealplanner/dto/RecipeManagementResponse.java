package com.sudha.mealplanner.dto;

import java.math.BigDecimal;


public record RecipeManagementResponse(
        Long id,
        String name,
        String mainIngredient,
        BigDecimal costPerPerson,
        BigDecimal proteinPerPerson,
        BigDecimal carbohydratesPerPerson,
        BigDecimal calciumPerPerson,
        String externalApiId
) {}