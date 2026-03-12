package com.example.loginapp.dto;
public class CartItemDto {
    private Long id;
    private String productName;
    private double price;
    private int quantity;
    private double total;  // price * quantity

    public CartItemDto() {}

    // ALL getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
