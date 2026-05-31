package com.ecommerce.project.controllers;

import com.ecommerce.project.model.category;
import com.ecommerce.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class categoryController {

    @Autowired
    private CategoryService categoryService;
    private List<category> categories = new ArrayList<>();

    @GetMapping("api/public/categories")
    public List<category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @PostMapping("api/public/categories")
    public String createCategory(@RequestBody category category){
        categoryService.createCategory(category);
        return "New category added successfully";
    }

    @DeleteMapping("api/admin/categories/{categoryID}")
    public String deleteCategory(@PathVariable Long categoryID){
        categoryService.deleteCategory(categoryID);
        return "Selected categoryID: "+categoryID+" is deleted successfully";
    }
}
