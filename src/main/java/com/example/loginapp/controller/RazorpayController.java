package com.example.loginapp.controller;

import com.example.loginapp.service.RazorpayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payments/razorpay")
public class RazorpayController {

    @Autowired
    private RazorpayService razorpayService;

    /**
     * POST /api/payments/razorpay/create
     * Body: { "amount": 13000, "orderId": 5 }   (amount in paise, e.g. ₹130 = 13000)
     * Returns: Razorpay order object { id, amount, currency }
     */
    @PostMapping("/create")
    public ResponseEntity<Map<String,Object>> createOrder(@RequestBody Map<String,Object> body) {
        try {
            int    amount  = (int) body.get("amount");   // in paise
            Long   orderId = Long.valueOf(body.get("orderId").toString());
            Map<String,Object> rzpOrder = razorpayService.createOrder(amount, orderId);
            return ResponseEntity.ok(rzpOrder);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * POST /api/payments/razorpay/verify
     * Body: {
     *   "razorpay_order_id":   "order_...",
     *   "razorpay_payment_id": "pay_...",
     *   "razorpay_signature":  "...",
     *   "orderId": 5
     * }
     */
    @PostMapping("/verify")
    public ResponseEntity<Map<String,String>> verifyPayment(@RequestBody Map<String,String> body) {
        try {
            boolean valid = razorpayService.verifyPayment(
                body.get("razorpay_order_id"),
                body.get("razorpay_payment_id"),
                body.get("razorpay_signature"),
                Long.valueOf(body.get("orderId"))
            );
            if (valid)
                return ResponseEntity.ok(Map.of("status","SUCCESS","message","Payment verified"));
            return ResponseEntity.badRequest()
                .body(Map.of("status","FAILURE","message","Invalid payment signature"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(Map.of("status","FAILURE","message", e.getMessage()));
        }
    }
}
