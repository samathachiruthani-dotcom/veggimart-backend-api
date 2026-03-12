package com.example.loginapp.repository;

import com.example.loginapp.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // ✅ Exact name match for price sync
    Optional<Product> findByNameIgnoreCase(String name);

    // ✅ Only fetch products with stock > 0 (used by shop frontend)
    List<Product> findByStockGreaterThan(int stock);

    // ✅ Set stock = 0 (unavailable) or 100 (available) by product id
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.stock = :stock WHERE p.id = :id")
    void updateStock(@Param("id") Long id, @Param("stock") int stock);
}