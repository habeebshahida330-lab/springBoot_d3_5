package com.example.demo.dao;

import com.example.demo.model.FoodOrder;
import com.example.demo.repository.FoodOrderRepository;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class FoodOrderDaoImpl implements FoodOrderDao {
    private final FoodOrderRepository repository;
    public FoodOrderDaoImpl(FoodOrderRepository repository) { this.repository = repository; }

    public FoodOrder save(FoodOrder order) { return repository.save(order); }
    public List<FoodOrder> findAll() { return repository.findAll(); }
    public Optional<FoodOrder> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public List<FoodOrder> findByPhoneNumber(String phoneNumber) { return repository.findByPhoneNumber(phoneNumber); }
    public List<FoodOrder> findByStatus(String status) { return repository.findByOrderStatusIgnoreCase(status); }
    public List<FoodOrder> findAmountGreaterThan(BigDecimal amount) { return repository.findByTotalAmountGreaterThan(amount); }
}
