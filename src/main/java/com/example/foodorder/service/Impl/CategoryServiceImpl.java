package com.example.foodorder.service.Impl;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.foodorder.dto.CategoryDTO;
import com.example.foodorder.dto.FoodDTO;
import com.example.foodorder.entities.Category;
import com.example.foodorder.entities.Food;
import com.example.foodorder.entities.RatingFood;
import com.example.foodorder.repository.CategoryRepository;
import com.example.foodorder.service.CategoryService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    @Override
    @Transactional
    public boolean addCateGory(String name) {
        Category category = new Category();
        category.setNameCate(name);
        if(categoryRepository.findByNameCate(name) != null){
            return false;
        }
        try {
            categoryRepository.save(category);
            return true;
        }catch (Exception e){
            log.error("Error adding category: {}", e.getMessage(), e);
        }
        return false;
    }

    @Override
    public Category findByName(String name) {
        return categoryRepository.findByNameCate(name);
    }

    @Override
    public List<CategoryDTO> getCategoryHomePage() {
        List<CategoryDTO> categoryDTOList = new ArrayList<>();
        List<Category> categoryList = categoryRepository.findAll();
        for (Category category : categoryList){
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setName(category.getNameCate());
            List<FoodDTO> foodDTOList = new ArrayList<>();
            for(Food food : category.getListFood()){
                FoodDTO foodDTO = new FoodDTO();
                foodDTO.setId(food.getId());
                foodDTO.setPrice(food.getPrice());
                foodDTO.setTitle(food.getTitle());
                foodDTO.setImage(food.getImage());
                foodDTO.setMaterial(food.getMaterial());
                foodDTO.setDetail(food.getDetail());
                foodDTO.setTimeServe(food.getTimeServe());
                foodDTOList.add(foodDTO);
            }
            categoryDTO.setFoodDTOList(foodDTOList);
            categoryDTOList.add(categoryDTO);
        }
        Collections.reverse(categoryDTOList);
        return categoryDTOList;
    }

    @Override
    @Transactional
    public boolean updateCategory(String name, String newName) {
        boolean isSuccess = false;

        try {
            Category category = categoryRepository.findByNameCate(name);
            if(category != null){
                category.setNameCate(newName);
                categoryRepository.save(category);
                isSuccess = true;
            }
        }catch (Exception e){
            log.error("Error updating category: {}", e.getMessage(), e);
        }

        return isSuccess;
    }

    @Override
    @Transactional
    public boolean deleteCategory(String name) {
        boolean isSuccess = false;

        try {
            categoryRepository.deleteByNameCate(name);
            isSuccess = true;
        }catch (Exception e){
            log.error("Error deleting category: {}", e.getMessage(), e);
        }

        return isSuccess;
    }

    private double calculateFoodRating(List<RatingFood> ratingFoodList){
        double total = 0;
        for(RatingFood ratingFood : ratingFoodList){
            total += ratingFood.getRatePoint();
        }

        DecimalFormat df = new DecimalFormat("#.#");
        return Double.parseDouble(df.format(total/ratingFoodList.size()));
    }
}
