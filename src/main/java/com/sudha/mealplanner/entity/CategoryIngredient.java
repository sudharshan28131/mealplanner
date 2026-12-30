
package com.sudha.mealplanner.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "category_ingredient")
public class CategoryIngredient {

    @EmbeddedId
    private CategoryIngredientId id;

    @ManyToOne
    @MapsId("categoryId")
    @JoinColumn(name = "category_id")
    private NutritionCategory category;

    @ManyToOne
    @MapsId("ingredientId")
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    public CategoryIngredient() {
    }

    public CategoryIngredientId getId() {
        return id;
    }

    public void setId(CategoryIngredientId id) {
        this.id = id;
    }

    public NutritionCategory getCategory() {
        return category;
    }

    public void setCategory(NutritionCategory category) {
        this.category = category;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }
}