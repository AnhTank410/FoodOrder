package com.example.foodorder.service.Impl;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.foodorder.dto.FoodDTO;
import com.example.foodorder.entities.Category;
import com.example.foodorder.entities.Food;
import com.example.foodorder.repository.CategoryRepository;
import com.example.foodorder.repository.FoodRepository;
import com.example.foodorder.service.CategoryService;
import com.example.foodorder.service.FileService;
import com.example.foodorder.service.FoodService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {
    private final FileService fileService;
    private final CategoryService categoryService;
    private final FoodRepository foodRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public boolean addFood(MultipartFile file, String title, double price, String material, String detail, int timeServe, String category_name) {
        boolean isInsertSuccess = false;
        try {
            String fileName = fileService.uploadFile(file);
            if(fileName!=null){
                Food food = new Food();
                food.setTitle(title);
                food.setPrice(price);
                food.setMaterial(material);
                food.setDetail(detail);
                food.setTimeServe(timeServe);
                food.setImage(fileName);
                food.setCategory(categoryService.findByName(category_name));

                foodRepository.save(food);
                isInsertSuccess = true;
            }
        }catch (Exception e){
            log.error("Error adding food: {}", e.getMessage(), e);
        }
        return isInsertSuccess;
    }

    @Override
    public boolean updateFood(int id, MultipartFile file, String title, double price, String material, String detail, int timeServe, String category_name) {
        boolean isUpdateSuccess = false;
        try {
            String fileName = fileService.uploadFile(file);
            if(fileName!=null){
                Food food = foodRepository.findFoodById(id);
                food.setTitle(title);
                food.setPrice(price);
                food.setMaterial(material);
                food.setDetail(detail);
                food.setTimeServe(timeServe);
                food.setImage(file.getOriginalFilename());
                food.setCategory(categoryService.findByName(category_name));

                foodRepository.save(food);
                isUpdateSuccess = true;
            }
        }catch (Exception e){
            log.error("Error updating food: {}", e.getMessage(), e);
        }
        return isUpdateSuccess;
    }

    @Override
    public boolean deleteFood(int id) {
        boolean isDeleteSuccess = false;
        try {
            foodRepository.deleteById(id);
            isDeleteSuccess = true;
        }catch (Exception e){
            log.error("Error deleting food: {}", e.getMessage(), e);
        }
        return isDeleteSuccess;
    }

    @Override
    public FoodDTO getById(int id) {
        FoodDTO foodDTO = new FoodDTO();
        Food food = foodRepository.findFoodById(id);
        if(food == null){
            return null;
        }
        foodDTO.setId(food.getId());
        foodDTO.setTitle(food.getTitle());
        foodDTO.setImage(food.getImage());
        foodDTO.setMaterial(food.getMaterial());
        foodDTO.setPrice(food.getPrice());
        foodDTO.setDetail(food.getDetail());
        return foodDTO;
    }

    @Override
    public List<FoodDTO> getAll() {

        List<Category> categoryList = categoryRepository.findAll();
        List<FoodDTO> foodDTOList = new ArrayList<>();
        for (Category category : categoryList){
            for(Food food : category.getListFood()){
                FoodDTO foodDTO = new FoodDTO();
                foodDTO.setId(food.getId());
                foodDTO.setImage(food.getImage());
                foodDTO.setTitle(food.getTitle());
                foodDTO.setPrice(food.getPrice());
                foodDTO.setMaterial(food.getMaterial());
                foodDTO.setDetail(food.getDetail());
                foodDTO.setTimeServe(food.getTimeServe());
                foodDTOList.add(foodDTO);
            }
        }
        return foodDTOList;
        
    }

}
