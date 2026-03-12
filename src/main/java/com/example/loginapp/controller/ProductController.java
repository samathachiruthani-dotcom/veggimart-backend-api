package com.example.loginapp.controller;

import com.example.loginapp.entity.Product;
import com.example.loginapp.service.ProductService;  // ADD THIS
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;  // CHANGE: Service, not Repo

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();  // Service call
    }
    @PostMapping("/seed")
    public String seedData() {
        productService.deleteAllProducts();


        Product[] veggies = {
                // ── TOMATOES & BASICS ──
                createProduct("Fresh Tomato",     45.0, "/images/tomato.jpg",       100),
                createProduct("Cherry Tomato",    80.0, "/images/cherrytomato.jpg",  50),

                // ── ONIONS & GARLIC ──
                createProduct("Red Onion",        30.0, "/images/onion.jpg",        200),
                createProduct("White Onion",      28.0, "/images/whiteonion.jpg",   150),
                createProduct("Garlic",           90.0, "/images/garlic.jpg",        80),
                createProduct("Ginger",           70.0, "/images/ginger.jpg",        90),

                // ── ROOT VEGETABLES ──
                createProduct("Orange Carrot",    25.0, "/images/carrot.jpg",       150),
                createProduct("White Potato",     20.0, "/images/potato.jpg",       300),
                createProduct("Sweet Potato",     35.0, "/images/sweetpotato.jpg",  100),
                createProduct("Beetroot",         40.0, "/images/beetroot.jpg",      80),
                createProduct("Radish",           20.0, "/images/radish.jpg",       120),
                createProduct("Turnip",           25.0, "/images/turnip.jpg",        60),

                // ── LEAFY GREENS ──
                createProduct("Spinach",          30.0, "/images/spinach.jpg",      100),
                createProduct("Cabbage",          28.0, "/images/cabbage.jpg",       60),
                createProduct("Lettuce",          50.0, "/images/lettuce.jpg",       40),
                createProduct("Fenugreek Leaves", 20.0, "/images/methi.jpg",        100),
                createProduct("Coriander",        15.0, "/images/coriander.jpg",    150),
                createProduct("Curry Leaves",     10.0, "/images/curryleaves.jpg",  200),

                // ── GOURDS ──
                createProduct("Ridge Gourd",      32.0, "/images/ridgegourd.jpg",   110),
                createProduct("Bottle Gourd",     25.0, "/images/bottlegourd.jpg",   90),
                createProduct("Bitter Gourd",     40.0, "/images/bittergourd.jpg",   70),
                createProduct("Snake Gourd",      30.0, "/images/snakegourd.jpg",    80),

                // ── OTHER VEGETABLES ──
                createProduct("Green Capsicum",   50.0, "/images/capsicum.jpg",      80),
                createProduct("Lady Finger",      40.0, "/images/ladyfinger.jpg",   120),
                createProduct("Purple Brinjal",   35.0, "/images/brinjal.jpg",       90),
                createProduct("French Beans",     60.0, "/images/beans.jpg",         70),
                createProduct("Green Peas",       55.0, "/images/greenpeas.jpg",     60),
                createProduct("Cauliflower",      45.0, "/images/cauliflower.jpg",   50),
                createProduct("Broccoli",         80.0, "/images/broccoli.jpg",      40),
                createProduct("Drumstick",        35.0, "/images/drumstick.jpg",     90),
        };

        for (Product veg : veggies) {
            productService.saveProduct(veg);
        }

        return "✅ 30 vegetables seeded successfully!";
    }

    // Helper method (add inside ProductController)
    private Product createProduct(String name, double price, String image, int stock) {
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setImageUrl(image);
        p.setStock(stock);
        return p;
    }

}


