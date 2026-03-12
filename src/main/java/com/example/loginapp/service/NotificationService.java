package com.example.loginapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final JavaMailSender mailSender;

    @Value("${admin.email}")
    private String adminEmail;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void notifyAdminNewOrder(String orderId, String customerName,
                                    String customerPhone, String address,
                                    Double totalAmount, String paymentMethod) {
        sendEmail(orderId, customerName, customerPhone, address, totalAmount, paymentMethod);
    }

    private void sendEmail(String orderId, String customerName, String customerPhone,
                           String address, Double totalAmount, String paymentMethod) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(adminEmail);
            message.setSubject("New Order Received: " + orderId);
            message.setText(
                    "New order placed on VeggieMart!\n\n" +
                            "Order ID   : " + orderId + "\n" +
                            "Customer   : " + customerName + "\n" +
                            "Phone      : " + customerPhone + "\n" +
                            "Address    : " + address + "\n" +
                            "Amount     : Rs." + totalAmount + "\n" +
                            "Payment    : " + paymentMethod + "\n\n" +
                            "Login to admin panel to view details."
            );
            mailSender.send(message);
            System.out.println("✅ Email sent to admin for order: " + orderId);
        } catch (Exception e) {
            System.err.println("❌ Email failed: " + e.getMessage());
        }
    }
}