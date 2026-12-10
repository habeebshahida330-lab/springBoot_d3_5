package com.example.demo.service;

import com.example.demo.model.ServiceRecord;
import java.math.BigDecimal;
import java.util.List;

public interface ServiceRecordService {
    ServiceRecord addService(ServiceRecord record);
    List<ServiceRecord> getAllServices();
    ServiceRecord getServiceById(Long id);
    ServiceRecord updateService(Long id, ServiceRecord record);
    void deleteService(Long id);
    List<ServiceRecord> getByVehicleNumber(String vehicleNumber);
    List<ServiceRecord> getByStatus(String status);
    List<ServiceRecord> getCostGreaterThan(BigDecimal cost);
    ServiceRecord updateStatus(Long id, String status);
}
