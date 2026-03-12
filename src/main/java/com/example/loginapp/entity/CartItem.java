package com.example.loginapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Product product;

    private int quantity;

    // ALL CORRECT getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    // FIXED LINES ↓
    public Product getProduct() { return product; }  // () and { return product; }
    public void setProduct(Product product) { this.product = product; }  // () not {

    public int getQuantity() { return quantity; }    // () and { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
