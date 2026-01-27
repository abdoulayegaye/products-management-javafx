package com.xoslu.tech.productsmanagementjavafx.services.impl;

import com.xoslu.tech.productsmanagementjavafx.config.DB;
import com.xoslu.tech.productsmanagementjavafx.entities.Product;
import com.xoslu.tech.productsmanagementjavafx.services.CategoryService;
import com.xoslu.tech.productsmanagementjavafx.services.ProductService;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private DB db = new DB();
    private ResultSet rs;
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    public boolean createProduct(Product product) {
        String sql = "INSERT INTO products (name, description, price, quantity, category_id) VALUES (?, ?, ?, ?, ?)";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, product.getName());
            db.getPstm().setString(2, product.getDescription());
            db.getPstm().setDouble(3, product.getPrice());
            db.getPstm().setInt(4, product.getQuantity());
            db.getPstm().setInt(5, product.getCategory().getId());
            int rowsAffected = db.executeMaj();
            db.closeConnection();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET name = ?, description = ?, price = ?, quantity = ?, category_id = ? WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, product.getName());
            db.getPstm().setString(2, product.getDescription());
            db.getPstm().setDouble(3, product.getPrice());
            db.getPstm().setInt(4, product.getQuantity());
            db.getPstm().setInt(5, product.getCategory().getId());
            db.getPstm().setInt(6, product.getId());
            int rowsAffected = db.executeMaj();
            db.closeConnection();
            return rowsAffected > 0;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            int rowsAffected = db.executeMaj();
            db.closeConnection();
            return rowsAffected > 0;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Product getProductById(int id) {
        Product product = null;
        String sql = "SELECT * FROM products WHERE id = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()) {
                product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setDescription(rs.getString("description"));
                product.setPrice(rs.getDouble("price"));
                product.setQuantity(rs.getInt("quantity"));
                product.setCategory(categoryService.getCategoryById(rs.getInt("category_id")));
            }
            db.closeConnection();
        }catch (Exception e) {
            e.printStackTrace();
        }
        return product;
    }

    @Override
    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY name ASC";
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setDescription(rs.getString("description"));
                product.setPrice(rs.getDouble("price"));
                product.setQuantity(rs.getInt("quantity"));
                product.setCategory(categoryService.getCategoryById(rs.getInt("category_id")));
                products.add(product);
            }
            db.closeConnection();
        }catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }
}
