package com.example.foodorder.controller;

import com.example.foodorder.dto.CategoryDTO;
import com.example.foodorder.payload.ResponseData;
import com.example.foodorder.service.CategoryService;
import com.example.foodorder.service.FileService;
import com.example.foodorder.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/home")
@RequiredArgsConstructor
public class HomePageController {
    private final CategoryService categoryService;
    private final FileService fileService;
    private final FoodService foodService;
    @GetMapping("/category")
    public ResponseEntity<?> getHomePageCategory(){
        ResponseData responseData = new ResponseData();
        List<CategoryDTO> categoryDTOList = categoryService.getCategoryHomePage();
        if(categoryDTOList!= null){
            responseData.setData(categoryDTOList);
            responseData.setSuccess(true);
        } else {
            responseData.setData("Can't get homepage category");
        }
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @GetMapping("/file/{target}/{filename:.+}")
    public ResponseEntity<?> getFile( @PathVariable String target, @PathVariable String filename){
        Resource resource = fileService.loadFile(filename, target);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"").body(resource);
    }
}
