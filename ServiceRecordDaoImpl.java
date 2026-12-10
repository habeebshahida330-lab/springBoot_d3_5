package com.example.demo.dao;

import com.example.demo.model.ServiceRecord;
import com.example.demo.repository.ServiceRecordRepository;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class ServiceRecordDaoImpl implements ServiceRecordDao {
    private final ServiceRecordRepository repository;
    public ServiceRecordDaoImpl(ServiceRecordRepository repository) { this.repository = repository; }

    public ServiceRecord save(ServiceRecord record) { return repository.save(record); }
    public List<ServiceRecord> findAll() { return repository.findAll(); }
    public Optional<ServiceRecord> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public List<ServiceRecord> findByVehicleNumber(String vehicleNumber) { return repository.findByVehicleNumberContainingIgnoreCase(vehicleNumber); }
    public List<ServiceRecord> findByStatus(String status) { return repository.findByServiceStatusIgnoreCase(status); }
    public List<ServiceRecord> findCostGreaterThan(BigDecimal cost) { return repository.findByServiceCostGreaterThan(cost); }
}
