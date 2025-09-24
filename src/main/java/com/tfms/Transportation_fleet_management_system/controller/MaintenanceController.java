package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.entity.Maintenance;
import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
import com.tfms.Transportation_fleet_management_system.service.MaintenanceService;
import com.tfms.Transportation_fleet_management_system.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/maintenance")
public class MaintenanceController {

    @Autowired
    private MaintenanceService maintenanceService;

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public String showMaintenancePage(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // Get all maintenance records for the table
        List<Maintenance> maintenanceRecords = maintenanceService.getAllMaintenanceRecords();
        model.addAttribute("maintenanceRecords", maintenanceRecords);

        // Get all vehicles for the dropdown
        List<Vehicle> allVehicles = vehicleService.getAllVehicles();
        model.addAttribute("allVehicles", allVehicles);

        // Add an empty object for the "Add New" form
        model.addAttribute("newMaintenanceRecord", new Maintenance());

        return "maintenance";
    }

    @PostMapping("/add")
    public String addMaintenanceRecord(@ModelAttribute Maintenance newMaintenanceRecord, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        maintenanceService.scheduleMaintenance(newMaintenanceRecord);
        return "redirect:/maintenance";
    }

    @PostMapping("/delete/{id}")
    public String deleteMaintenanceRecord(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // maintenanceService.deleteMaintenanceRecord(id); // A delete method needs to be implemented in the service
        return "redirect:/maintenance";
    }
    
 // Add this method to your MaintenanceController class
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // Repopulate the model with all necessary data
        List<Maintenance> maintenanceRecords = maintenanceService.getAllMaintenanceRecords();
        model.addAttribute("maintenanceRecords", maintenanceRecords);
        List<Vehicle> allVehicles = vehicleService.getAllVehicles();
        model.addAttribute("allVehicles", allVehicles);

        // Add the specific record to be edited to the model
        // This will pre-fill the form
        Maintenance recordToEdit = maintenanceService.getMaintenanceRecordById(id);
        model.addAttribute("newMaintenanceRecord", recordToEdit);

        return "maintenance";
    }
}