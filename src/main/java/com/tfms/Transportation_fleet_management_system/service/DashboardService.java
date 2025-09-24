package com.tfms.Transportation_fleet_management_system.service;
import com.tfms.Transportation_fleet_management_system.entity.Maintenance;
import com.tfms.Transportation_fleet_management_system.entity.Trip;
import com.tfms.Transportation_fleet_management_system.entity.DashboardStatsDTO;
import com.tfms.Transportation_fleet_management_system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class DashboardService {

    @Autowired private VehicleRepository vehicleRepository;
    @Autowired private TripRepository tripRepository;
    @Autowired private MaintenanceRepository maintenanceRepository;

    public DashboardStatsDTO getDashboardStats() {
        DashboardStatsDTO dto = new DashboardStatsDTO();
        
        dto.setAvailableVehicles(vehicleRepository.countByStatus("Available"));
        dto.setInUseVehicles(vehicleRepository.countByStatus("In Use"));
        dto.setScheduledMaintenance(maintenanceRepository.countByStatus("Scheduled"));

        // Calculate stats for today's trips
        LocalDate today = LocalDate.now();
        Date startOfDay = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endOfDay = Date.from(today.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        dto.setTodaysTrips(tripRepository.countByStartTimeBetween(startOfDay, endOfDay));

        return dto;
    }

    public List<Trip> getRecentTrips() {
        return tripRepository.findTop5ByOrderByStartTimeDesc();
    }

    public List<Maintenance> getRecentMaintenance() {
        return maintenanceRepository.findTop5ByOrderByScheduledDateDesc();
    }
}
