package com.example.productorders.service;

import com.example.productorders.entity.Order;
import com.example.productorders.entity.User;

public interface OrderService {
    Order checkout(User user);
}

