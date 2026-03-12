package com.example.loginapp.service;

import com.example.loginapp.entity.CartItem;
import com.example.loginapp.entity.Order;
import com.example.loginapp.entity.User;
import com.example.loginapp.repository.CartItemRepository;
import com.example.loginapp.repository.OrderRepository;
import com.example.loginapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepo;
    @Autowired private CartItemRepository cartRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private EmailService emailService;

    public Order checkout(Long userId, String customerName, String phone, String address) {
        User user = userRepo.findById(userId).orElseThrow();

        List<CartItem> cartItems = cartRepo.findByUserId(userId);
        double total = cartItems.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        String itemSummary = cartItems.stream()
                .map(item -> item.getProduct().getName() + " x" + item.getQuantity())
                .collect(Collectors.joining(", "));

        Order order = new Order();
        order.setUser(user);
        order.setCustomerName(customerName);
        order.setPhoneNumber(phone);
        order.setDeliveryAddress(address);
        order.setTotalAmount(total);
        order.setStatus("PENDING");

        orderRepo.save(order);

        // ✅ Send email to customer
        try {
            emailService.sendOrderConfirmation(
                    user.getEmail(),
                    customerName,
                    itemSummary,
                    total
            );
        } catch (Exception e) {
            System.err.println("❌ Email failed: " + e.getMessage());
        }

        // WhatsApp/SMS removed — will be added in production
        cartRepo.deleteAll(cartItems);

        return order;
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    public Order getOrderById(Long orderId) {
        return orderRepo.findById(orderId).orElseThrow();
    }

    public Order save(Order order) {
        return orderRepo.save(order);
    }
}