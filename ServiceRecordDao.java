package com.example.demo.dao;

import com.example.demo.model.ServiceRecord;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ServiceRecordDao {
    ServiceRecord save(ServiceRecord record);
    List<ServiceRecord> findAll();
    Optional<ServiceRecord> findById(Long id);
    void deleteById(Long id);
    List<ServiceRecord> findByVehicleNumber(String vehicleNumber);
    List<ServiceRecord> findByStatus(String status);
    List<ServiceRecord> findCostGreaterThan(BigDecimal cost);
}
