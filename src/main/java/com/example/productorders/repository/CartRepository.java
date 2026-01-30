package com.example.productorders.repository;

import com.example.productorders.entity.Cart;
import com.example.productorders.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
