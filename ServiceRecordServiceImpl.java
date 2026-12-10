package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.ServiceRecord;
import com.example.demo.repository.ServiceRecordRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ServiceRecordServiceImpl implements ServiceRecordService {
    private final ServiceRecordRepository repository;
    public ServiceRecordServiceImpl(ServiceRecordRepository repository) { this.repository = repository; }
    public ServiceRecord addService(ServiceRecord record) { record.setServiceId(null); return repository.save(record); }
    public List<ServiceRecord> getAllServices() { return repository.findAll(); }
    public ServiceRecord getServiceById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Service record not found with id: " + id)); }
    public ServiceRecord updateService(Long id, ServiceRecord record) {
        ServiceRecord existing = getServiceById(id);
        existing.setOwnerName(record.getOwnerName()); existing.setVehicleNumber(record.getVehicleNumber()); existing.setVehicleModel(record.getVehicleModel());
        existing.setServiceType(record.getServiceType()); existing.setServiceCost(record.getServiceCost()); existing.setServiceDate(record.getServiceDate()); existing.setServiceStatus(record.getServiceStatus());
        return repository.save(existing);
    }
    public void deleteService(Long id) { getServiceById(id); repository.deleteById(id); }
    public List<ServiceRecord> getByVehicleNumber(String vehicleNumber) { return repository.findByVehicleNumberContainingIgnoreCase(vehicleNumber); }
    public List<ServiceRecord> getByStatus(String status) { return repository.findByServiceStatusIgnoreCase(status); }
    public List<ServiceRecord> getCostGreaterThan(BigDecimal cost) { return repository.findByServiceCostGreaterThan(cost); }
    public ServiceRecord updateStatus(Long id, String status) { ServiceRecord existing = getServiceById(id); existing.setServiceStatus(status); return repository.save(existing); }
}
