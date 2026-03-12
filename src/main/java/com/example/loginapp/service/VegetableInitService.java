package com.example.loginapp.service;

import com.example.loginapp.entity.Product;
import com.example.loginapp.entity.Vegetable;
import com.example.loginapp.repository.ProductRepository;
import com.example.loginapp.repository.VegetableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VegetableInitService implements ApplicationRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VegetableRepository vegetableRepository;

    // ✅ Runs automatically every time Spring Boot starts
    @Override
    public void run(ApplicationArguments args) throws Exception {

        // Only sync if vegetables table is EMPTY
        // (won't overwrite any manual admin changes)
        long count = vegetableRepository.count();
        if (count == 0) {
            System.out.println("🥦 Vegetables table is empty — auto-populating from products...");

            List<Product> products = productRepository.findAll();

            for (Product product : products) {
                Vegetable veg = new Vegetable();
                veg.setName(product.getName());
                veg.setPricePerKg(product.getPrice());   // copy price from products
                veg.setUnit("kg");
                veg.setAvailable(true);
                veg.setEmoji(getEmojiForName(product.getName())); // smart emoji matching

                vegetableRepository.save(veg);
            }

            System.out.println("✅ Auto-populated " + products.size() + " vegetables from products table!");
        } else {
            System.out.println("✅ Vegetables table already has " + count + " items — skipping auto-populate.");
        }
    }

    // ── Smart emoji based on product name ──────────────────
    private String getEmojiForName(String name) {
        if (name == null) return "🥗";
        String n = name.toLowerCase();

        if (n.contains("tomato"))                        return "🍅";
        if (n.contains("potato") || n.contains("aloo")) return "🥔";
        if (n.contains("onion"))                         return "🧅";
        if (n.contains("carrot"))                        return "🥕";
        if (n.contains("garlic"))                        return "🧄";
        if (n.contains("ginger"))                        return "🫚";
        if (n.contains("spinach") || n.contains("palak"))return "🥬";
        if (n.contains("cabbage"))                       return "🥬";
        if (n.contains("lettuce"))                       return "🥬";
        if (n.contains("capsicum") || n.contains("pepper")) return "🫑";
        if (n.contains("brinjal") || n.contains("eggplant")) return "🍆";
        if (n.contains("lady finger") || n.contains("okra") || n.contains("bhindi")) return "🌿";
        if (n.contains("beetroot") || n.contains("beet")) return "🫀";
        if (n.contains("radish") || n.contains("mooli")) return "🌱";
        if (n.contains("turnip"))                        return "🌱";
        if (n.contains("gourd") || n.contains("lauki") || n.contains("tinda")) return "🥒";
        if (n.contains("coriander") || n.contains("cilantro")) return "🌿";
        if (n.contains("curry"))                         return "🌿";
        if (n.contains("fenugreek") || n.contains("methi")) return "🌿";
        if (n.contains("corn") || n.contains("maize"))   return "🌽";
        if (n.contains("pea"))                           return "🫛";
        if (n.contains("mushroom"))                      return "🍄";
        if (n.contains("lemon") || n.contains("lime"))   return "🍋";
        if (n.contains("chilli") || n.contains("chili")) return "🌶️";

        return "🥗"; // default
    }
}