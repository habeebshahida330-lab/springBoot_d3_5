package com.example.demo.service;

import com.example.demo.model.FoodOrder;
import java.math.BigDecimal;
import java.util.List;

public interface FoodOrderService {
    FoodOrder placeOrder(FoodOrder order);
    List<FoodOrder> getAllOrders();
    FoodOrder getOrderById(Long id);
    FoodOrder updateOrder(Long id, FoodOrder order);
    void deleteOrder(Long id);
    List<FoodOrder> getByPhoneNumber(String phoneNumber);
    List<FoodOrder> getByStatus(String status);
    List<FoodOrder> getAmountGreaterThan(BigDecimal amount);
    FoodOrder updateStatus(Long id, String status);
}
