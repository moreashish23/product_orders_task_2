package com.example.productorders.service.imlp;

import com.example.productorders.entity.Product;
import com.example.productorders.exception.ResourceNotFoundException;
import com.example.productorders.repository.CategoryRepository;
import com.example.productorders.repository.ProductRepository;
import com.example.productorders.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepo;
    @Autowired
    CategoryRepository categoryRepo;


    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public Product updateProduct(Long productId, Product product) {
        Product existing = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());

        return productRepo.save(existing);
    }


    public void enableDisableProduct(Long productId, boolean status) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        product.setEnabled(status);
        productRepo.save(product);
    }

    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepo.findByCategoryIdAndEnabledTrue(categoryId);
    }
}

