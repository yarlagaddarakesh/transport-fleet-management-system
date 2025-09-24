package com.tfms.Transportation_fleet_management_system.service;
import java.util.List;

import com.tfms.Transportation_fleet_management_system.entity.Fuel;
import com.tfms.Transportation_fleet_management_system.repository.FuelRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

@Service
public class FuelService {

    @Autowired
    private FuelRepository fuelRepository;

    public List<Fuel> getAllFuelRecords() {
        return fuelRepository.findAll(Sort.by(Sort.Direction.DESC, "fuelId"));
    }

    // Renamed to handle both creating and updating
    public Fuel saveFuelRecord(Fuel fuel) {
        return fuelRepository.save(fuel);
    }

    // Added method to find a single record for editing
    public Fuel getFuelRecordById(Integer id) {
        return fuelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Fuel record not found with id: " + id));
    }

    // Added a robust delete method
    public void deleteFuelRecord(Integer id) {
        if (!fuelRepository.existsById(id)) {
            throw new EntityNotFoundException("Fuel record not found with id: " + id);
        }
        fuelRepository.deleteById(id);
    }
}