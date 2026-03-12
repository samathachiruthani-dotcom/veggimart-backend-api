package com.example.loginapp.dto;

public class PaymentDto {
    private String paymentMethod;  // "UPI" or "COD"
    private String transactionId;  // "UPI123456"

    // Getters/Setters
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
}
