package com.ecommerce.project.service;

import com.ecommerce.project.model.category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    private List<category> categories = new ArrayList<>();
    private Long nextID = 1L;
    @Override
    public List<category> getAllCategories() {
        return categories;
    }

    @Override
    public void createCategory(category category) {
        category.setCategoryID(nextID++);
        categories.add(category);

    }
}
