package com.example.loginapp.controller;

import com.example.loginapp.dto.CheckoutDto;
import com.example.loginapp.entity.Order;
import com.example.loginapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public Order checkout(@RequestBody CheckoutDto dto) {
        return orderService.checkout(dto.getUserId(), dto.getCustomerName(),
                dto.getPhoneNumber(), dto.getDeliveryAddress());
    }

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }
}
