package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.entity.Trip;
// import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
// Assume you have a Driver entity/service
// import com.tfms.Transportation_fleet_management_system.entity.Driver;
import com.tfms.Transportation_fleet_management_system.service.TripService;
import com.tfms.Transportation_fleet_management_system.service.VehicleService;
// import com.tfms.Transportation_fleet_management_system.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
// import java.util.List;
import jakarta.servlet.http.HttpSession;

//In your TripController.java class

@Controller
public class TripController {

 @Autowired
 private TripService tripService;

 @Autowired
 private VehicleService vehicleService;

 @GetMapping("/trips")
 public String showTripsPage(Model model, HttpSession session) {
     if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
         return "redirect:/"; // Redirect to login if not logged in
     }
     model.addAttribute("trips", tripService.getAllTrips());
     model.addAttribute("allVehicles", vehicleService.getAllVehicles());
     model.addAttribute("newTrip", new Trip());
     return "trips";
 }

 // This method now handles both ADDING and UPDATING
 @PostMapping("/trips/add")
 public String saveTrip(@ModelAttribute("newTrip") @Valid Trip trip, BindingResult bindingResult, Model model, HttpSession session) {
     if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
         return "redirect:/"; // Redirect to login if not logged in
     }
     if (bindingResult.hasErrors()) {
         model.addAttribute("allVehicles", vehicleService.getAllVehicles()); // Re-add vehicles for dropdown
         model.addAttribute("trips", tripService.getAllTrips()); // Re-add existing trips
         return "trips"; // Return to the form with errors
     }
     tripService.saveTrip(trip); // Calls the renamed service method
     return "redirect:/trips";
 }

 // ADD THIS METHOD to show the pre-filled edit form
 @GetMapping("/trips/edit/{id}")
 public String showEditForm(@PathVariable("id") Integer id, Model model, HttpSession session) {
     if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
         return "redirect:/"; // Redirect to login if not logged in
     }
     model.addAttribute("trips", tripService.getAllTrips());
     model.addAttribute("allVehicles", vehicleService.getAllVehicles());
     // Find the trip to edit and pass it to the form
     model.addAttribute("newTrip", tripService.getTripById(id));
     return "trips";
 }

 // This method is now complete
 @PostMapping("/trips/delete/{id}")
 public String deleteTrip(@PathVariable("id") Integer id, HttpSession session) {
     if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
         return "redirect:/"; // Redirect to login if not logged in
     }
     tripService.deleteTrip(id); 
     return "redirect:/trips";
 }
}