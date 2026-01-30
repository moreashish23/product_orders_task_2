package com.example.productorders.service;

import com.example.productorders.entity.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product);

    Product updateProduct(Long productId, Product product);

    void enableDisableProduct(Long productId, boolean status);

    List<Product> getProductsByCategory(Long categoryId);
}

