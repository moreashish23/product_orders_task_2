package com.example.productorders.controller.admin;

import com.example.productorders.entity.Inventory;
import com.example.productorders.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/inventory")
@PreAuthorize("hasRole('ADMIN')")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PutMapping("/{productId}")
    public Inventory updateInventory(
            @PathVariable Long productId,
            @RequestParam int quantity) {

        return inventoryService.updateInventory(productId, quantity);
    }
}

