package com.example.loginapp.repository;

import com.example.loginapp.entity.Vegetable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface VegetableRepository extends JpaRepository<Vegetable, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Vegetable v SET v.pricePerKg = :price, v.available = :available WHERE v.id = :id")
    void updatePriceAndAvailability(@Param("id") Long id,
                                    @Param("price") Double price,
                                    @Param("available") Boolean available);
}
