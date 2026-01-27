package com.xoslu.tech.productsmanagementjavafx.services;

import com.xoslu.tech.productsmanagementjavafx.entities.Product;

import java.util.List;

public interface ProductService {
    boolean createProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
    Product getProductById(int id);
    List<Product> getProducts();
}
