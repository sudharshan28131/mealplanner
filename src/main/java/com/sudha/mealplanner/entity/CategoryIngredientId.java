package com.sudha.mealplanner.entity;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

@Embeddable
public class CategoryIngredientId implements Serializable {

    private Long categoryId;
    private Long ingredientId;

    public CategoryIngredientId() {
    }

    public CategoryIngredientId(Long categoryId, Long ingredientId) {
        this.categoryId = categoryId;
        this.ingredientId = ingredientId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CategoryIngredientId)) return false;

        CategoryIngredientId other = (CategoryIngredientId) obj;

        return Objects.equals(categoryId, other.categoryId)
                && Objects.equals(ingredientId, other.ingredientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryId, ingredientId);
    }
}