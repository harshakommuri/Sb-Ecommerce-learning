package com.ecommerce.project.service;

import com.ecommerce.project.model.category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    @Override
    public void deleteCategory(Long categoryID) {
        category category = categories.stream().
                filter(category1 -> Objects.equals(category1.getCategoryID(), categoryID)).
                findFirst().get();
        categories.remove(category);
    }
}
