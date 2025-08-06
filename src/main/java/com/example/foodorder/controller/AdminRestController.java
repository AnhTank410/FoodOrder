package com.example.foodorder.controller;


import com.example.foodorder.service.CategoryService;
import com.example.foodorder.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminRestController {

    private final CategoryService categoryService;
    private final FoodService foodService;

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/hello")
    public String sayHello ()
    { return "Hello" ;}


}
