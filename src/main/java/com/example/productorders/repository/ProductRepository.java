package com.example.productorders.repository;

import com.example.productorders.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryIdAndEnabledTrue(Long categoryId);
}

