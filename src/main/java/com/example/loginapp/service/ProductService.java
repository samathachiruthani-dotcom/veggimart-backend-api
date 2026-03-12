package com.example.loginapp.service;

import com.example.loginapp.entity.Product;
import com.example.loginapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    // ✅ Only returns products with stock > 0
    // When admin marks a vegetable as Unavailable → stock becomes 0 → disappears from shop
    public List<Product> getAllProducts() {
        return productRepo.findByStockGreaterThan(0);
    }

    public Product saveProduct(Product product) {
        return productRepo.save(product);
    }

    public void deleteAllProducts() {
        productRepo.deleteAll();
    }
}