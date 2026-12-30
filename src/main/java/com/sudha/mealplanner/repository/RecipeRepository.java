package com.sudha.mealplanner.repository;

import com.sudha.mealplanner.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    @Query("""
        SELECT r FROM Recipe r
        WHERE r.mainIngredient.name = :ingredient
        AND r.costPerPerson <= :budget
        AND EXISTS (
            SELECT ci FROM CategoryIngredient ci
            WHERE ci.ingredient = r.mainIngredient
            AND ci.category.name = :category
        )
        ORDER BY
            CASE
                WHEN :category = 'Protein' THEN r.proteinPerPerson
                WHEN :category = 'Carbohydrates' THEN r.carbohydratesPerPerson
                WHEN :category = 'Calcium' THEN r.calciumPerPerson
            END DESC
        """)
    List<Recipe> recommendRecipes(
            @Param("category") String category,
            @Param("ingredient") String ingredient,
            @Param("budget") BigDecimal budget
    );
}