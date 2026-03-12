package com.example.loginapp.controller;

import com.example.loginapp.dto.AddToCartDto;
import com.example.loginapp.dto.CartItemDto;
import com.example.loginapp.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public String addToCart(@RequestBody AddToCartDto dto) {
        cartService.addToCart(dto.getUserId(), dto.getProductId(), dto.getQuantity());
        return "Added to cart!";
    }

    @GetMapping("/user/{userId}")
    public List<CartItemDto> getCart(@PathVariable Long userId) {
        return cartService.getCartItems(userId);
    }
}
