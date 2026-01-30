package com.example.productorders.controller.admin;

import com.example.productorders.entity.Product;
import com.example.productorders.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/products")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @PutMapping("/{productId}")
    public Product updateProduct(
            @PathVariable Long productId,
            @RequestBody Product product) {

        return productService.updateProduct(productId, product);
    }

    @PutMapping("/{productId}/status")
    public void enableDisable(
            @PathVariable Long productId,
            @RequestParam boolean enabled) {

        productService.enableDisableProduct(productId, enabled);
    }
}

