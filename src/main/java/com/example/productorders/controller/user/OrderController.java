package com.example.productorders.controller.user;

import com.example.productorders.entity.Order;
import com.example.productorders.entity.User;
import com.example.productorders.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@PreAuthorize("hasRole('USER')")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public Order checkout(@AuthenticationPrincipal User user) {
        return orderService.checkout(user);
    }
}
