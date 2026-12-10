package com.example.demo.controller;

import com.example.demo.model.FoodOrder;
import com.example.demo.service.FoodOrderService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {
    private final FoodOrderService service;
    public FoodOrderController(FoodOrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<FoodOrder> placeOrder(@Valid @RequestBody FoodOrder order) { return ResponseEntity.status(HttpStatus.CREATED).body(service.placeOrder(order)); }
    @GetMapping
    public List<FoodOrder> getAllOrders() { return service.getAllOrders(); }
    @GetMapping("/{id}")
    public FoodOrder getOrderById(@PathVariable Long id) { return service.getOrderById(id); }
    @PutMapping("/{id}")
    public FoodOrder updateOrder(@PathVariable Long id, @Valid @RequestBody FoodOrder order) { return service.updateOrder(id, order); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) { service.deleteOrder(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/phone/{phoneNumber}")
    public List<FoodOrder> getByPhone(@PathVariable String phoneNumber) { return service.getByPhoneNumber(phoneNumber); }
    @GetMapping("/search/phone")
    public List<FoodOrder> searchByPhone(@RequestParam String phone) { return service.getByPhoneNumber(phone); }
    @GetMapping("/status/{status}")
    public List<FoodOrder> getByStatus(@PathVariable String status) { return service.getByStatus(status); }
    @GetMapping("/amount/above-500")
    public List<FoodOrder> getAmountAbove500() { return service.getAmountGreaterThan(new BigDecimal("500")); }
    @PatchMapping("/{id}/status")
    public FoodOrder updateStatus(@PathVariable Long id, @RequestParam String status) { return service.updateStatus(id, status); }
}
