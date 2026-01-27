package com.xoslu.tech.productsmanagementjavafx.services;

import com.xoslu.tech.productsmanagementjavafx.entities.Category;

import java.util.List;

public interface CategoryService {
    Category getCategoryById(int id);
    List<Category> getAllCategories();
}
