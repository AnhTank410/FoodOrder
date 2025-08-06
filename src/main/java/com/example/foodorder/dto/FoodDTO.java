package com.example.foodorder.dto;

import lombok.Data;

@Data
public class FoodDTO {
    private int id;
    private String image;
    private String title;
    private double price;
    private String material;
    private String detail;
    private int timeServe;
    private CategoryDTO categoryDTO;
}
