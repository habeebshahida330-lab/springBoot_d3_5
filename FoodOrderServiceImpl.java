package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.FoodOrder;
import com.example.demo.repository.FoodOrderRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class FoodOrderServiceImpl implements FoodOrderService {
    private final FoodOrderRepository repository;
    public FoodOrderServiceImpl(FoodOrderRepository repository) { this.repository = repository; }
    public FoodOrder placeOrder(FoodOrder order) { order.setOrderId(null); return repository.save(order); }
    public List<FoodOrder> getAllOrders() { return repository.findAll(); }
    public FoodOrder getOrderById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Food order not found with id: " + id)); }
    public FoodOrder updateOrder(Long id, FoodOrder order) {
        FoodOrder existing = getOrderById(id);
        existing.setCustomerName(order.getCustomerName()); existing.setPhoneNumber(order.getPhoneNumber()); existing.setFoodItem(order.getFoodItem());
        existing.setQuantity(order.getQuantity()); existing.setTotalAmount(order.getTotalAmount()); existing.setOrderStatus(order.getOrderStatus()); existing.setOrderDate(order.getOrderDate());
        return repository.save(existing);
    }
    public void deleteOrder(Long id) { getOrderById(id); repository.deleteById(id); }
    public List<FoodOrder> getByPhoneNumber(String phoneNumber) { return repository.findByPhoneNumber(phoneNumber); }
    public List<FoodOrder> getByStatus(String status) { return repository.findByOrderStatusIgnoreCase(status); }
    public List<FoodOrder> getAmountGreaterThan(BigDecimal amount) { return repository.findByTotalAmountGreaterThan(amount); }
    public FoodOrder updateStatus(Long id, String status) { FoodOrder existing = getOrderById(id); existing.setOrderStatus(status); return repository.save(existing); }
}
