package com.tfms.Transportation_fleet_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Date;
import java.util.List;

import com.tfms.Transportation_fleet_management_system.entity.Fuel;

public interface FuelRepository extends JpaRepository<Fuel, Integer> {
    List<Fuel> findByVehicleVehicleIdAndDateBetween(Integer vehicleId, Date startDate, Date endDate);
    List<Fuel> findByDateBetween(Date startDate, Date endDate);

}
