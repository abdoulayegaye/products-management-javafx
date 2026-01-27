package com.xoslu.tech.productsmanagementjavafx.services.impl;

import com.xoslu.tech.productsmanagementjavafx.config.DB;
import com.xoslu.tech.productsmanagementjavafx.entities.Category;
import com.xoslu.tech.productsmanagementjavafx.services.CategoryService;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    private DB db = new DB();
    private ResultSet rs;

    @Override
    public Category getCategoryById(int id) {
        Category category = null;
        String sql = "SELECT * FROM categories WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()){
                category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
            }
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories ORDER BY name ASC";
        try{
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()){
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                categories.add(category);
            }
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return categories;
    }
}
