package com.example.demo.repository;

import com.example.demo.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
    List<FoodOrder> findByPhoneNumber(String phoneNumber);
    List<FoodOrder> findByOrderStatusIgnoreCase(String orderStatus);
    List<FoodOrder> findByTotalAmountGreaterThan(BigDecimal totalAmount);
}
