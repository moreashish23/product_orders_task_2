package com.example.productorders.service.imlp;

import com.example.productorders.entity.*;
import com.example.productorders.exception.CartEmptyException;
import com.example.productorders.exception.InsufficientInventoryException;
import com.example.productorders.exception.ResourceNotFoundException;
import com.example.productorders.repository.CartRepository;
import com.example.productorders.repository.InventoryRepository;
import com.example.productorders.repository.OrderRepository;
import com.example.productorders.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    CartRepository cartRepo;
    @Autowired
    InventoryRepository inventoryRepo;
    @Autowired
    OrderRepository orderRepo;


    public Order checkout(User user) {

        Cart cart = cartRepo.findByUser(user)
                .orElseThrow(() -> new CartEmptyException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new CartEmptyException("Cart is empty");
        }


        for (CartItem item : cart.getItems()) {
            Inventory inv = inventoryRepo.findByProduct(item.getProduct())
                    .orElseThrow(() -> new ResourceNotFoundException("Inventory missing"));

            if (item.getQuantity() > inv.getQuantity()) {
                throw new InsufficientInventoryException(
                        "Insufficient stock for " + item.getProduct().getName()
                );
            }
        }

        Order order = new Order();
        order.setUser(user);

        for (CartItem item : cart.getItems()) {

            Inventory inv = inventoryRepo.findByProduct(item.getProduct()).get();
            inv.setQuantity(inv.getQuantity() - item.getQuantity());
            inventoryRepo.save(inv);

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProductId(item.getProduct().getId());
            oi.setQuantity(item.getQuantity());
            oi.setPrice(item.getProduct().getPrice());

            order.getItems().add(oi);
        }

        cart.getItems().clear();
        cartRepo.save(cart);

        return orderRepo.save(order);
    }
}

