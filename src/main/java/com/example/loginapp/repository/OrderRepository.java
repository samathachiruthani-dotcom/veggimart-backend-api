package com.example.loginapp.repository;


import com.example.loginapp.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);  // Get user's order history
    List<Order> findAllByOrderByCreatedAtDesc(); // Admin - all orders newest first

    @Modifying
    @Transactional
    @org.springframework.data.jpa.repository.Query(
            "UPDATE Order o SET o.status = :status WHERE o.orderId = :orderId")
    void updatePaymentStatus(
            @org.springframework.data.repository.query.Param("orderId") String orderId,
            @org.springframework.data.repository.query.Param("status") String status);

    @Modifying
    @Transactional
    @org.springframework.data.jpa.repository.Query(
            "UPDATE Order o SET o.status = :status WHERE o.id = :id")
    void updateStatusById(
            @org.springframework.data.repository.query.Param("id") Long id,
            @org.springframework.data.repository.query.Param("status") String status);
}





