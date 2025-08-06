package com.example.foodorder.service;

import com.example.foodorder.dto.FoodDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FoodService {
    boolean addFood(    MultipartFile file,
                        String title,
                        double price,
                        String material,
                        String detail,
                        int timeServe,
                        String category_name);

    boolean updateFood( int id,
                        MultipartFile file,
                        String title,
                        double price,
                        String material,
                        String detail,
                        int timeServe,
                        String category_name);
    boolean deleteFood(int id);

    FoodDTO getById(int id);
    List<FoodDTO> getAll();
}
