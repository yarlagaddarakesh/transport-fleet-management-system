package com.tfms.Transportation_fleet_management_system.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tfms.Transportation_fleet_management_system.entity.Trip;

public interface TripRepository extends JpaRepository<Trip, Integer> {

	// New method to count trips that have been completed (have an end time)
	long countByEndTimeIsNotNull();

	// New method to count trips that are currently active (no end time)
	long countByEndTimeIsNull();

	List<Trip> findTop5ByOrderByStartTimeDesc();

	long countByStartTimeBetween(Date start, Date end);

    List<Trip> findByVehicleVehicleIdAndStartTimeBetween(Integer vehicleId, Date startDate, Date endDate);
    List<Trip> findByStartTimeBetween(Date startDate, Date endDate);

}
