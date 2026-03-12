package com.example.loginapp.service;

import com.example.loginapp.entity.Order;
import com.example.loginapp.repository.OrderRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
public class RazorpayService {

    @Value("${razorpay.key-id}")
    private String keyId;

    @Value("${razorpay.key-secret}")
    private String keySecret;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderService orderService;

    /**
     * Creates a Razorpay order for the given amount (in paise).
     * Returns map with Razorpay order id, amount, currency.
     */
    public Map<String,Object> createOrder(int amountInPaise, Long ourOrderId) throws RazorpayException {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject options = new JSONObject();
        options.put("amount",   amountInPaise);
        options.put("currency", "INR");
        options.put("receipt",  "order_" + ourOrderId);
        options.put("notes",    new JSONObject().put("veggiemartOrderId", ourOrderId));

        com.razorpay.Order rzpOrder = client.orders.create(options);

        Map<String,Object> result = new HashMap<>();
        result.put("id",       rzpOrder.get("id"));
        result.put("amount",   rzpOrder.get("amount"));
        result.put("currency", rzpOrder.get("currency"));
        return result;
    }

    /**
     * Verifies the Razorpay payment signature using HMAC-SHA256.
     * If valid, marks our Order as PAID.
     */
    public boolean verifyPayment(String rzpOrderId, String rzpPaymentId,
                                  String rzpSignature, Long ourOrderId) {
        try {
            // Verify signature: HMAC_SHA256(orderId + "|" + paymentId, keySecret)
            String payload = rzpOrderId + "|" + rzpPaymentId;
            String generated = hmacSha256(payload, keySecret);

            if (!generated.equals(rzpSignature)) return false;

            // Mark order as PAID in our database
            Order order = orderRepository.findById(ourOrderId).orElse(null);
            if (order != null) {
                order.setStatus("PAID");
                orderRepository.save(order);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private String hmacSha256(String data, String secret) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
