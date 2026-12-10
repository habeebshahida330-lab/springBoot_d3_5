package com.example.demo.repository;

import com.example.demo.model.ServiceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {
    List<ServiceRecord> findByVehicleNumberContainingIgnoreCase(String vehicleNumber);
    List<ServiceRecord> findByServiceStatusIgnoreCase(String serviceStatus);
    List<ServiceRecord> findByServiceCostGreaterThan(BigDecimal serviceCost);
}
