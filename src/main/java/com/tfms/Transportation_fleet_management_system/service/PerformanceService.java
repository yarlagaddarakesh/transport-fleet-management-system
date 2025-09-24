package com.tfms.Transportation_fleet_management_system.service;

import com.tfms.Transportation_fleet_management_system.entity.Fuel;
import com.tfms.Transportation_fleet_management_system.entity.Maintenance;
import com.tfms.Transportation_fleet_management_system.entity.Performance;
import com.tfms.Transportation_fleet_management_system.entity.Trip;
import com.tfms.Transportation_fleet_management_system.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PerformanceService {

    @Autowired private PerformanceRepository performanceRepository;
    //@Autowired private VehicleRepository vehicleRepository;
    @Autowired private TripRepository tripRepository;
    @Autowired private FuelRepository fuelRepository; 
    @Autowired private MaintenanceRepository maintenanceRepository;

    /**
     * Retrieves a list of all performance reports.
     * @return A List of all Performance entities.
     */
    public List<Performance> getAllReports() {
        return performanceRepository.findAll(Sort.by(Sort.Direction.DESC, "performanceId"));
    }

    /**
     * Saves a new performance report to the database.
     * @param report The Performance object to save.
     * @return The saved Performance entity.
     */
    public Performance generateReport(Performance report) {
        return performanceRepository.save(report);
    }
    
    /**
     * Deletes a performance report by its ID.
     * @param reportId The ID of the report to delete.
     * @throws EntityNotFoundException if the report with the given ID is not found.
     */
    public void deleteReport(Integer reportId) {
        if (!performanceRepository.existsById(reportId)) {
            throw new EntityNotFoundException("Performance report with ID " + reportId + " not found.");
        }
        performanceRepository.deleteById(reportId);
    }

    public Performance saveReport(Performance report) {
        return performanceRepository.save(report);
    }

    public Performance findReportById(Integer id) {
        return performanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Report not found with id: " + id));
    }

    // Methods for generating specific reports
    public List<Fuel> getFuelReportData(Integer vehicleId, Date startDate, Date endDate) {
        if (vehicleId != null) {
            return fuelRepository.findByVehicleVehicleIdAndDateBetween(vehicleId, startDate, endDate);
        } else {
            return fuelRepository.findByDateBetween(startDate, endDate);
        }
    }

    public List<Trip> getTripsReportData(Integer vehicleId, Date startDate, Date endDate) {
        if (vehicleId != null) {
            return tripRepository.findByVehicleVehicleIdAndStartTimeBetween(vehicleId, startDate, endDate);
        } else {
            return tripRepository.findByStartTimeBetween(startDate, endDate);
        }
    }

    public List<Maintenance> getMaintenanceReportData(Integer vehicleId, Date startDate, Date endDate) {
        if (vehicleId != null) {
            return maintenanceRepository.findByVehicleVehicleIdAndScheduledDateBetween(vehicleId, startDate, endDate);
        } else {
            return maintenanceRepository.findByScheduledDateBetween(startDate, endDate);
        }
    }

    public Map<String, List<?>> getAllReportsData(Integer vehicleId, Date startDate, Date endDate) {
        Map<String, List<?>> reports = new HashMap<>();
        reports.put("fuelReports", getFuelReportData(vehicleId, startDate, endDate));
        reports.put("tripsReports", getTripsReportData(vehicleId, startDate, endDate));
        reports.put("maintenanceReports", getMaintenanceReportData(vehicleId, startDate, endDate));
        return reports;
    }
}