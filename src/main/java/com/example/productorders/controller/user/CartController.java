package com.example.productorders.controller.user;

import com.example.productorders.entity.Cart;
import com.example.productorders.entity.User;
import com.example.productorders.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@PreAuthorize("hasRole('USER')")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Cart addItem(
            @AuthenticationPrincipal User user,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        return cartService.addItem(user, productId, quantity);
    }

    @PutMapping("/update/{cartItemId}")
    public Cart updateItem(
            @AuthenticationPrincipal User user,
            @PathVariable Long cartItemId,
            @RequestParam int quantity) {

        return cartService.updateItem(user, cartItemId, quantity);
    }

    @DeleteMapping("/remove/{cartItemId}")
    public Cart removeItem(
            @AuthenticationPrincipal User user,
            @PathVariable Long cartItemId) {

        return cartService.removeItem(user, cartItemId);
    }

    @GetMapping
    public Cart viewCart(@AuthenticationPrincipal User user) {
        return cartService.getCart(user);
    }
}

