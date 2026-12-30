package com.sudha.mealplanner.repository;

import com.sudha.mealplanner.entity.NutritionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NutritionCategoryRepository
        extends JpaRepository<NutritionCategory, Long> {

    Optional<NutritionCategory> findByNameIgnoreCase(String name);
}