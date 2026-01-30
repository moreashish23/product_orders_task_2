package com.example.productorders.controller.superadmin;

import com.example.productorders.entity.Order;
import com.example.productorders.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/super-admin/orders")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class SuperAdminOrderController {

    @Autowired
    private OrderRepository orderRepo;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
}

