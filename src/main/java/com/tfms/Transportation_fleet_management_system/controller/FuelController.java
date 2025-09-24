package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.entity.Fuel;
// import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
import com.tfms.Transportation_fleet_management_system.service.FuelService;
import com.tfms.Transportation_fleet_management_system.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
// import java.util.List;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/fuel")
public class FuelController {

    @Autowired
    private FuelService fuelService;

    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public String showFuelPage(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        model.addAttribute("fuelRecords", fuelService.getAllFuelRecords());
        model.addAttribute("allVehicles", vehicleService.getAllVehicles());
        model.addAttribute("newFuelRecord", new Fuel());
        return "fuel";
    }

    // This method now handles both ADDING and UPDATING records
    @PostMapping("/add")
    public String saveFuelRecord(@ModelAttribute("newFuelRecord") Fuel newFuelRecord, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        fuelService.saveFuelRecord(newFuelRecord);
        return "redirect:/fuel";
    }

    // This method shows the form pre-filled with data for editing
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        model.addAttribute("fuelRecords", fuelService.getAllFuelRecords());
        model.addAttribute("allVehicles", vehicleService.getAllVehicles());
        model.addAttribute("newFuelRecord", fuelService.getFuelRecordById(id)); // Pass the record to edit
        return "fuel";
    }

    // This method now correctly handles deleting a record
    @PostMapping("/delete/{id}")
    public String deleteFuelRecord(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        fuelService.deleteFuelRecord(id);
        return "redirect:/fuel";
    }
}