package com.sudha.mealplanner.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "recipe")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @ManyToOne
    @JoinColumn(name = "main_ingredient_id", nullable = false)
    private Ingredient mainIngredient;

    @Column(name = "cost_per_person", nullable = false)
    private BigDecimal costPerPerson;

    @Column(name = "protein_per_person")
    private BigDecimal proteinPerPerson;

    @Column(name = "carbohydrates_per_person")
    private BigDecimal carbohydratesPerPerson;

    @Column(name = "calcium_per_person")
    private BigDecimal calciumPerPerson;

    @Column(name = "external_api_id", length = 150)
    private String externalApiId;

    public Recipe() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Ingredient getMainIngredient() {
        return mainIngredient;
    }

    public void setMainIngredient(Ingredient mainIngredient) {
        this.mainIngredient = mainIngredient;
    }

    public BigDecimal getCostPerPerson() {
        return costPerPerson;
    }

    public void setCostPerPerson(BigDecimal costPerPerson) {
        this.costPerPerson = costPerPerson;
    }

    public BigDecimal getProteinPerPerson() {
        return proteinPerPerson;
    }

    public void setProteinPerPerson(BigDecimal proteinPerPerson) {
        this.proteinPerPerson = proteinPerPerson;
    }

    public BigDecimal getCarbohydratesPerPerson() {
        return carbohydratesPerPerson;
    }

    public void setCarbohydratesPerPerson(BigDecimal carbohydratesPerPerson) {
        this.carbohydratesPerPerson = carbohydratesPerPerson;
    }

    public BigDecimal getCalciumPerPerson() {
        return calciumPerPerson;
    }

    public void setCalciumPerPerson(BigDecimal calciumPerPerson) {
        this.calciumPerPerson = calciumPerPerson;
    }

    public String getExternalApiId() {
        return externalApiId;
    }

    public void setExternalApiId(String externalApiId) {
        this.externalApiId = externalApiId;
    }
}