package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    @Autowired private DashboardService dashboardService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // Get the main statistics for the cards
        model.addAttribute("stats", dashboardService.getDashboardStats());
        
        // Get the most recent activities for the table
        model.addAttribute("recentTrips", dashboardService.getRecentTrips());
        model.addAttribute("recentMaintenance", dashboardService.getRecentMaintenance());

        return "dashboard"; // Renders dashboard.html
    }
}