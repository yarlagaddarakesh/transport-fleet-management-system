package com.tfms.Transportation_fleet_management_system.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tfms.Transportation_fleet_management_system.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Integer> {

	List<Maintenance> findTop5ByOrderByScheduledDateDesc();

	long countByStatus(String status);

    List<Maintenance> findByVehicleVehicleIdAndScheduledDateBetween(Integer vehicleId, Date startDate, Date endDate);
    List<Maintenance> findByScheduledDateBetween(Date startDate, Date endDate);

}
