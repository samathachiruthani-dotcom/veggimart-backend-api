package com.example.loginapp.controller;

import com.example.loginapp.dto.PaymentDto;
import com.example.loginapp.entity.Order;
import com.example.loginapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private OrderService orderService;

    @PutMapping("/pay/{orderId}")
    public String processPayment(@PathVariable Long orderId, @RequestBody PaymentDto dto) {
        Order order = orderService.getOrderById(orderId);

        if (dto.getPaymentMethod().equals("UPI")) {
            order.setStatus("PAID");
        } else if (dto.getPaymentMethod().equals("COD")) {
            order.setStatus("COD_PENDING");
        }

        orderService.save(order);
        return "Payment successful! Order #" + orderId + " confirmed.";
    }
}
