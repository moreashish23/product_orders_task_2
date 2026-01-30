package com.example.productorders.service.imlp;

import com.example.productorders.entity.Cart;
import com.example.productorders.entity.CartItem;
import com.example.productorders.entity.Product;
import com.example.productorders.entity.User;
import com.example.productorders.exception.CartEmptyException;
import com.example.productorders.exception.ResourceNotFoundException;
import com.example.productorders.repository.CartItemRepository;
import com.example.productorders.repository.CartRepository;
import com.example.productorders.repository.ProductRepository;
import com.example.productorders.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    CartRepository cartRepo;
    @Autowired
    ProductRepository productRepo;
    @Autowired
    CartItemRepository cartItemRepo;

    private Cart getOrCreateCart(User user) {
        return cartRepo.findByUser(user)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUser(user);
                    return cartRepo.save(cart);
                });
    }


    public Cart addItem(User user, Long productId, int quantity) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Cart cart = getOrCreateCart(user);

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);

        cart.getItems().add(item);
        return cartRepo.save(cart);
    }


    public Cart updateItem(User user, Long cartItemId, int quantity) {

        CartItem item = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        item.setQuantity(quantity);
        cartItemRepo.save(item);

        return item.getCart();
    }


    public Cart removeItem(User user, Long cartItemId) {

        CartItem item = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        Cart cart = item.getCart();
        cart.getItems().remove(item);
        cartItemRepo.delete(item);

        return cart;
    }


    public Cart getCart(User user) {
        return cartRepo.findByUser(user)
                .orElseThrow(() -> new CartEmptyException("Cart is empty"));
    }
}

