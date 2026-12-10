package com.example.demo.controller;

import com.example.demo.model.ServiceRecord;
import com.example.demo.service.ServiceRecordService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceRecordController {
    private final ServiceRecordService service;
    public ServiceRecordController(ServiceRecordService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ServiceRecord> addService(@Valid @RequestBody ServiceRecord record) { return ResponseEntity.status(HttpStatus.CREATED).body(service.addService(record)); }
    @GetMapping
    public List<ServiceRecord> getAllServices() { return service.getAllServices(); }
    @GetMapping("/{id}")
    public ServiceRecord getServiceById(@PathVariable Long id) { return service.getServiceById(id); }
    @PutMapping("/{id}")
    public ServiceRecord updateService(@PathVariable Long id, @Valid @RequestBody ServiceRecord record) { return service.updateService(id, record); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) { service.deleteService(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/vehicle/{vehicleNumber}")
    public List<ServiceRecord> getByVehicle(@PathVariable String vehicleNumber) { return service.getByVehicleNumber(vehicleNumber); }
    @GetMapping("/search/vehicle")
    public List<ServiceRecord> searchByVehicle(@RequestParam String number) { return service.getByVehicleNumber(number); }
    @GetMapping("/status/{status}")
    public List<ServiceRecord> getByStatus(@PathVariable String status) { return service.getByStatus(status); }
    @GetMapping("/cost/above-5000")
    public List<ServiceRecord> getCostAbove5000() { return service.getCostGreaterThan(new BigDecimal("5000")); }
    @PatchMapping("/{id}/status")
    public ServiceRecord updateStatus(@PathVariable Long id, @RequestParam String status) { return service.updateStatus(id, status); }
}
