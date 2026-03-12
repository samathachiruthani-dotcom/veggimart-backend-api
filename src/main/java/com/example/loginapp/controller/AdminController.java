package com.example.loginapp.controller;

import com.example.loginapp.entity.Order;
import com.example.loginapp.entity.Vegetable;
import com.example.loginapp.repository.OrderRepository;
import com.example.loginapp.repository.ProductRepository;
import com.example.loginapp.repository.VegetableRepository;
import com.example.loginapp.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
// Note: List is still used for getAllOrders and getAllVegetables

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private VegetableRepository vegetableRepository;

    @Autowired
    private ProductRepository productRepository;   // ✅ NEW

    @Autowired
    private NotificationService notificationService;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;

    // ─────────────────────────────────────────
    // ✅ ADMIN LOGIN
    // ─────────────────────────────────────────
    @PostMapping("/admin/login")
    public ResponseEntity<Map<String, Object>> adminLogin(@RequestBody Map<String, String> body) {
        Map<String, Object> response = new HashMap<>();
        String email    = body.get("email");
        String password = body.get("password");

        if (adminEmail.equals(email) && adminPassword.equals(password)) {
            response.put("success", true);
            response.put("token", "admin-secret-token-2024");
            response.put("message", "Login successful");
        } else {
            response.put("success", false);
            response.put("message", "Wrong email or password!");
        }
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // ✅ PLACE ORDER (Customer)
    // ─────────────────────────────────────────
    @PostMapping("/place-order")
    public ResponseEntity<Map<String, Object>> placeOrder(@RequestBody Order order) {
        Map<String, Object> response = new HashMap<>();
        try {
            String orderId = "ORD-" + System.currentTimeMillis();
            order.setOrderId(orderId);
            order.setStatus("PENDING");
            notificationService.notifyAdminNewOrder(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getPhoneNumber(),
                    order.getDeliveryAddress(),
                    order.getTotalAmount(),
                    order.getPaymentMethod()
            );
            response.put("success", true);
            response.put("orderId", orderId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ─────────────────────────────────────────
    // ✅ GET ALL ORDERS
    // ─────────────────────────────────────────
    @GetMapping("/admin/orders")
    public ResponseEntity<Map<String, Object>> getAllOrders() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Order> orders = orderRepository.findAllByOrderByCreatedAtDesc();
            response.put("success", true);
            response.put("orders", orders);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ─────────────────────────────────────────
    // ✅ UPDATE ORDER STATUS
    // ─────────────────────────────────────────
    @PutMapping("/admin/update-order-status")
    public ResponseEntity<Map<String, Object>> updateOrderStatus(@RequestBody Map<String, String> body) {
        Map<String, Object> response = new HashMap<>();
        try {
            orderRepository.updatePaymentStatus(body.get("orderId"), body.get("status"));
            response.put("success", true);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            return ResponseEntity.status(500).body(response);
        }
    }

    // ─────────────────────────────────────────
    // ✅ GET ALL VEGETABLES
    // ─────────────────────────────────────────
    @GetMapping("/admin/vegetables")
    public ResponseEntity<Map<String, Object>> getAllVegetables() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Vegetable> vegetables = vegetableRepository.findAll();
            response.put("success", true);
            response.put("vegetables", vegetables);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            return ResponseEntity.status(500).body(response);
        }
    }

    // ─────────────────────────────────────────
    // ✅ UPDATE VEGETABLE PRICE + SYNC TO PRODUCTS
    // PUT /api/admin/update-vegetable/{id}
    // Body: { "pricePerKg": 45.0, "available": true }
    //
    // Logic:
    //   1. Update price & availability in `vegetables` table
    //   2. Find matching product in `products` table by name (case-insensitive)
    //   3. Update its price too → customers see updated price immediately
    // ─────────────────────────────────────────
    @PutMapping("/admin/update-vegetable/{id}")
    public ResponseEntity<Map<String, Object>> updateVegetable(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body) {

        Map<String, Object> response = new HashMap<>();
        try {
            Double  price     = Double.valueOf(body.get("pricePerKg").toString());
            Boolean available = Boolean.valueOf(body.get("available").toString());

            // ── Step 1: Update vegetables table ──
            vegetableRepository.updatePriceAndAvailability(id, price, available);

            // ── Step 2: Get vegetable name to find matching product ──
            Optional<Vegetable> vegOpt = vegetableRepository.findById(id);
            if (vegOpt.isPresent()) {
                String vegName = vegOpt.get().getName(); // e.g. "Fresh Tomato"

                // ── Step 3: EXACT name match → "Fresh Tomato" only updates "Fresh Tomato"
                // NOT "Cherry Tomato" or any other partial match
                Optional<com.example.loginapp.entity.Product> matchedProduct =
                        productRepository.findByNameIgnoreCase(vegName);

                if (matchedProduct.isPresent()) {
                    com.example.loginapp.entity.Product p = matchedProduct.get();

                    // ── Sync price ──
                    p.setPrice(price);

                    // ── Sync availability via stock ──
                    // available=true  → restore stock to 100 (visible in shop)
                    // available=false → set stock to 0   (hidden/disabled in shop)
                    if (!available) {
                        p.setStock(0);   // marks as out of stock → shop hides it
                    } else {
                        // Only restore stock if it was 0 (i.e. we disabled it before)
                        // Don't overwrite real stock numbers
                        if (p.getStock() == 0) {
                            p.setStock(100); // restore to default available stock
                        }
                    }

                    productRepository.save(p);
                    response.put("synced", true);
                    response.put("syncedTo", vegName);
                    response.put("stockSet", p.getStock());
                } else {
                    response.put("synced", false);
                    response.put("syncNote", "No product found with exact name: " + vegName);
                }
            }

            response.put("success", true);
            response.put("message", "Vegetable updated and synced to shop!");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}