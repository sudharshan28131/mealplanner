package com.sudha.mealplanner.dto;

import java.math.BigDecimal;

public class RecipeResponse {

    private String name;
    private String mainIngredient;
    private BigDecimal costPerPerson;
    private BigDecimal proteinPerPerson;
    private Integer servings;
    private BigDecimal totalCost;
    private BigDecimal totalBudget;
    private BigDecimal remainingBudget;

    public RecipeResponse(
            String name,
            String mainIngredient,
            BigDecimal costPerPerson,
            BigDecimal proteinPerPerson,
            Integer servings,
            BigDecimal budgetPerPerson) {

        this.name = name;
        this.mainIngredient = mainIngredient;
        this.costPerPerson = costPerPerson;
        this.proteinPerPerson = proteinPerPerson;
        this.servings = servings;

        this.totalCost = costPerPerson.multiply(
                BigDecimal.valueOf(servings));

        this.totalBudget = budgetPerPerson.multiply(
                BigDecimal.valueOf(servings));

        this.remainingBudget = totalBudget.subtract(totalCost);
    }

    public String getName() {
        return name;
    }

    public String getMainIngredient() {
        return mainIngredient;
    }

    public BigDecimal getCostPerPerson() {
        return costPerPerson;
    }

    public BigDecimal getProteinPerPerson() {
        return proteinPerPerson;
    }

    public Integer getServings() {
        return servings;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public BigDecimal getTotalBudget() {
        return totalBudget;
    }

    public BigDecimal getRemainingBudget() {
        return remainingBudget;
    }
}