package com.example.productorders.service.imlp;

import com.example.productorders.entity.Inventory;
import com.example.productorders.entity.Product;
import com.example.productorders.exception.ResourceNotFoundException;
import com.example.productorders.repository.InventoryRepository;
import com.example.productorders.repository.ProductRepository;
import com.example.productorders.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    InventoryRepository inventoryRepo;
    @Autowired
    ProductRepository productRepo;


    public Inventory updateInventory(Long productId, int quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Inventory inventory = inventoryRepo.findByProduct(product)
                .orElseGet(() -> {
                    Inventory inv = new Inventory();
                    inv.setProduct(product);
                    return inv;
                });

        inventory.setQuantity(quantity);
        return inventoryRepo.save(inventory);
    }
}

