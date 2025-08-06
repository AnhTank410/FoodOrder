package com.example.foodorder.repository;

import com.example.foodorder.entities.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Integer> {
    Food findFoodById(int id);
    void deleteById(int id);
}
