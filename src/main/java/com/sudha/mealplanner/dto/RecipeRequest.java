package com.sudha.mealplanner.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RecipeRequest(

        @NotBlank
        String name,

        @NotNull
        Long ingredientId,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal costPerPerson,

        BigDecimal proteinPerPerson,

        BigDecimal carbohydratesPerPerson,

        BigDecimal calciumPerPerson,

        String externalApiId

) {}