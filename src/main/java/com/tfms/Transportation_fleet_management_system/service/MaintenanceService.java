package com.tfms.Transportation_fleet_management_system.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import com.tfms.Transportation_fleet_management_system.entity.Maintenance;
import com.tfms.Transportation_fleet_management_system.repository.MaintenanceRepository;

import java.util.List;

@Service
public class MaintenanceService {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    public List<Maintenance> getAllMaintenanceRecords() {
        return maintenanceRepository.findAll(Sort.by(Sort.Direction.DESC, "maintenanceId"));
    }

    public Maintenance scheduleMaintenance(Maintenance maintenance) {
        // Logic for scheduling maintenance and updating status
        return maintenanceRepository.save(maintenance);
    }
    
 // Add this method to your MaintenanceService class
    public Maintenance getMaintenanceRecordById(Integer id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance record not found for id :: " + id));
    }
}