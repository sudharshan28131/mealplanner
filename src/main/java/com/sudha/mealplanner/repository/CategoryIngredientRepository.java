package com.sudha.mealplanner.repository;

import com.sudha.mealplanner.entity.CategoryIngredient;
import com.sudha.mealplanner.entity.CategoryIngredientId;
import com.sudha.mealplanner.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryIngredientRepository
        extends JpaRepository<CategoryIngredient, CategoryIngredientId> {

    @Query("SELECT ci.ingredient FROM CategoryIngredient ci WHERE ci.category.id = :categoryId")
    List<Ingredient> findIngredientsByCategoryId(
            @Param("categoryId") Long categoryId
    );
}