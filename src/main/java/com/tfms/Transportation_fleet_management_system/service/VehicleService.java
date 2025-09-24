package com.tfms.Transportation_fleet_management_system.service;

import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
import com.tfms.Transportation_fleet_management_system.repository.VehicleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.List;
//import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll(Sort.by(Sort.Direction.DESC, "vehicleId"));
    }

    public Vehicle getVehicleById(Integer id) {
        // Use orElseThrow for better error handling if a vehicle isn't found
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id: " + id));
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        // This single method works for both adding (insert) and editing (update)
        // If vehicle.vehicleId is null, it's an INSERT.
        // If vehicle.vehicleId is not null, it's an UPDATE.
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(Integer id) {
        // Improved delete method
        if (!vehicleRepository.existsById(id)) {
            throw new EntityNotFoundException("Cannot delete. Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }
}