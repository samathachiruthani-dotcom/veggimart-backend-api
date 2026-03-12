package com.example.loginapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${admin.email}")
    private String adminEmail;

    public void sendOrderConfirmation(String toEmail, String customerName,
                                      String items, double total) {
        // Email to customer
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(toEmail);
        msg.setSubject("✅ VeggieMart - Order Confirmed!");
        msg.setText(
                "Hi " + customerName + ",\n\n" +
                        "Your order has been placed successfully!\n\n" +
                        "Items: " + items + "\n" +
                        "Total: ₹" + total + "\n\n" +
                        "We will deliver soon. Thank you! 🥦\n\n" +
                        "- VeggieMart Team"
        );
        mailSender.send(msg);

        // Also notify admin
        SimpleMailMessage adminMsg = new SimpleMailMessage();
        adminMsg.setTo(adminEmail);
        adminMsg.setSubject("🛒 New Order from " + customerName);
        adminMsg.setText(
                "New order received!\n\n" +
                        "Customer: " + customerName + "\n" +
                        "Items: " + items + "\n" +
                        "Total: ₹" + total
        );
        mailSender.send(adminMsg);
    }
}