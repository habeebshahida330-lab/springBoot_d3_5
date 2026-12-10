package com.example.demo.dao;

import com.example.demo.model.FoodOrder;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface FoodOrderDao {
    FoodOrder save(FoodOrder order);
    List<FoodOrder> findAll();
    Optional<FoodOrder> findById(Long id);
    void deleteById(Long id);
    List<FoodOrder> findByPhoneNumber(String phoneNumber);
    List<FoodOrder> findByStatus(String status);
    List<FoodOrder> findAmountGreaterThan(BigDecimal amount);
}
