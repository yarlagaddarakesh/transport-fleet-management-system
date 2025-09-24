package com.tfms.Transportation_fleet_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tfms.Transportation_fleet_management_system.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle,Integer>{

    long countByStatus(String status);

	
}
