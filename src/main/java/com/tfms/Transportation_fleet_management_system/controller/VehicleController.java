package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
import com.tfms.Transportation_fleet_management_system.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // Method to display the main page with vehicle list and add form
    @GetMapping
    public String showVehiclesPage(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        model.addAttribute("vehicles", vehicles);
        model.addAttribute("newVehicle", new Vehicle()); // For the "Add New Vehicle" form
        return "vehicles";
    }

    // Method to handle both ADDING and UPDATING a vehicle
    @PostMapping("/add")
    public String saveVehicle(@ModelAttribute("newVehicle") @Valid Vehicle vehicle, BindingResult bindingResult, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        if (bindingResult.hasErrors()) {
            List<Vehicle> vehicles = vehicleService.getAllVehicles();
            model.addAttribute("vehicles", vehicles);
            return "vehicles"; // Return to the form with errors
        }
        vehicleService.saveVehicle(vehicle);
        return "redirect:/vehicles";
    }

    // Method to show the PRE-FILLED edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        model.addAttribute("vehicles", vehicles); // For the table
        model.addAttribute("newVehicle", vehicleService.getVehicleById(id)); // For the pre-filled form
        return "vehicles";
    }

    // Method to handle DELETING a vehicle
    @PostMapping("/delete/{id}")
    public String deleteVehicle(@PathVariable("id") Integer id, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        vehicleService.deleteVehicle(id);
        return "redirect:/vehicles";
    }
}