package com.example.productorders.service;


import com.example.productorders.entity.Inventory;

public interface InventoryService {

    Inventory updateInventory(Long productId, int quantity);
}

