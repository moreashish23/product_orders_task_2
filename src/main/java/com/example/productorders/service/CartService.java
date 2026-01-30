package com.example.productorders.service;

import com.example.productorders.entity.Cart;
import com.example.productorders.entity.User;

public interface CartService {

    Cart addItem(User user, Long productId, int quantity);

    Cart updateItem(User user, Long cartItemId, int quantity);

    Cart removeItem(User user, Long cartItemId);

    Cart getCart(User user);
}

