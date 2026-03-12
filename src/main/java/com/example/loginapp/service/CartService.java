package com.example.loginapp.service;

import com.example.loginapp.dto.CartItemDto;
import com.example.loginapp.entity.CartItem;
import com.example.loginapp.entity.Product;
import com.example.loginapp.entity.User;
import com.example.loginapp.repository.CartItemRepository;
import com.example.loginapp.repository.ProductRepository;
import com.example.loginapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    public void addToCart(Long userId, Long productId, int quantity) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = new CartItem();
        item.setUser(user);
        item.setProduct(product);
        item.setQuantity(quantity);
        cartRepo.save(item);
    }

    public List<CartItemDto> getCartItems(Long userId) {
        List<CartItem> items = cartRepo.findByUserId(userId);
        return items.stream()
                .map(item -> {
                    CartItemDto dto = new CartItemDto();
                    dto.setId(item.getId());
                    dto.setProductName(item.getProduct().getName());
                    dto.setPrice(item.getProduct().getPrice());
                    dto.setQuantity(item.getQuantity());
                    dto.setTotal(item.getProduct().getPrice() * item.getQuantity());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
