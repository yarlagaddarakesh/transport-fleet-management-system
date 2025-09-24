package com.tfms.Transportation_fleet_management_system.controller;

import com.tfms.Transportation_fleet_management_system.entity.Fuel;
import com.tfms.Transportation_fleet_management_system.entity.Maintenance;
import com.tfms.Transportation_fleet_management_system.entity.Performance;
import com.tfms.Transportation_fleet_management_system.entity.Trip;
import com.tfms.Transportation_fleet_management_system.entity.Vehicle;
import com.tfms.Transportation_fleet_management_system.service.PerformanceService;
import com.tfms.Transportation_fleet_management_system.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
//itextpdf imports
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPCell;
import java.io.ByteArrayOutputStream;


@Controller
@RequestMapping("/performance")
public class PerformanceController {

    @Autowired private PerformanceService performanceService;
    @Autowired private VehicleService vehicleService; // Inject VehicleService

    @GetMapping
    public String showPerformancePage(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // Add data for dashboard charts (removed as per request)
        // model.addAttribute("stats", performanceService.getDashboardStatistics());
        // Add data for the reports table
        model.addAttribute("reports", performanceService.getAllReports());
        // Add data for the form's vehicle dropdown
        model.addAttribute("allVehicles", vehicleService.getAllVehicles());
        // Add empty object for the "Generate Report" form
        model.addAttribute("newReport", new Performance());
        return "performance";
    }

    // This method handles both ADDING and UPDATING reports
    @PostMapping("/add")
    public String saveReport(@ModelAttribute("newReport") Performance report, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        if (report.getPerformanceId() == 0) { // New report
            report.setGeneratedOn(new Date());
        }
        performanceService.saveReport(report); // You'll need a saveReport method
        return "redirect:/performance";
    }

    @PostMapping("/generate-report")
    public String generateReport(@ModelAttribute("newReport") Performance report, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // Set generatedOn date for new reports
        if (report.getPerformanceId() == 0) {
            report.setGeneratedOn(new Date());
        }
        performanceService.saveReport(report); // Save the report to the database
        return "redirect:/performance"; // Redirect to the performance page to display the new report in the list
    }

    // Handle accidental GET requests to /generate-report by redirecting to the main performance page
    @GetMapping("/generate-report")
    public String handleGenerateReportGet(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        return "redirect:/performance";
    }

    @GetMapping("/download/{id}")
    public void downloadPdf(@PathVariable("id") Integer id, HttpServletResponse response, HttpSession session) throws Exception {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            response.sendRedirect("/"); // Redirect to login if not logged in
            return;
        }
        Performance report = performanceService.findReportById(id);
        
        response.setContentType("application/pdf");
        String headerKey = "Content-Disposition";
        
        // Generate dynamic filename
        String vehicleRegNumber = "";
        if (report.getVehicle() != null && report.getVehicle().getVehicleId() != 0) {
            Vehicle selectedVehicle = vehicleService.getVehicleById(report.getVehicle().getVehicleId());
            if (selectedVehicle != null) {
                vehicleRegNumber = selectedVehicle.getRegistrationNumber() + "_";
            }
        }
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
        String timestamp = dateFormat.format(new Date());
        String fileName = vehicleRegNumber + report.getReportType().replace(" ", "_") + "_" + timestamp + ".pdf";
        
        String headerValue = "attachment; filename=" + fileName;
        response.setHeader(headerKey, headerValue);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, baos);
        document.open();

        document.add(new Paragraph("Report Type: " + report.getReportType()));
        document.add(new Paragraph("Date Range: " + report.getStartDate() + " to " + report.getEndDate()));

        String reportContent = "";
        if (report.getReportType().equals("Fuel report")) {
            List<Fuel> fuelData = performanceService.getFuelReportData(report.getVehicle() != null ? report.getVehicle().getVehicleId() : null, report.getStartDate(), report.getEndDate());
            document.add(new Paragraph("\n--- Fuel Report Details ---\n"));
            document.add(new Paragraph("\n"));
            PdfPTable fuelTable = new PdfPTable(4); // 4 columns for Fuel report
            fuelTable.setWidthPercentage(100);
            fuelTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
            fuelTable.addCell(new PdfPCell(new Paragraph("Date")));
            fuelTable.addCell(new PdfPCell(new Paragraph("Quantity")));
            fuelTable.addCell(new PdfPCell(new Paragraph("Cost")));
            
            for (Fuel fuel : fuelData) {
                fuelTable.addCell(fuel.getVehicle().getRegistrationNumber());
                fuelTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(fuel.getDate()));
                fuelTable.addCell(String.valueOf(fuel.getFuelQuantity()));
                fuelTable.addCell(String.valueOf(fuel.getCost()));
            }
            document.add(fuelTable);

        } else if (report.getReportType().equals("Trips report")) {
            List<Trip> tripsData = performanceService.getTripsReportData(report.getVehicle() != null ? report.getVehicle().getVehicleId() : null, report.getStartDate(), report.getEndDate());
            document.add(new Paragraph("\n--- Trips Report Details ---\n"));
            document.add(new Paragraph("\n"));
            PdfPTable tripsTable = new PdfPTable(6); // 6 columns for Trips report
            tripsTable.setWidthPercentage(100);
            tripsTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
            tripsTable.addCell(new PdfPCell(new Paragraph("Driver ID")));
            tripsTable.addCell(new PdfPCell(new Paragraph("Start Location")));
            tripsTable.addCell(new PdfPCell(new Paragraph("Start Time")));
            tripsTable.addCell(new PdfPCell(new Paragraph("End Location")));
            tripsTable.addCell(new PdfPCell(new Paragraph("End Time")));

            for (Trip trip : tripsData) {
                tripsTable.addCell(trip.getVehicle().getRegistrationNumber());
                tripsTable.addCell(String.valueOf(trip.getDriverId()));
                tripsTable.addCell(trip.getStartLocation());
                tripsTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(trip.getStartTime()));
                tripsTable.addCell(trip.getEndLocation());
                tripsTable.addCell(trip.getEndTime() != null ? new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(trip.getEndTime()) : "N/A");
            }
            document.add(tripsTable);

        } else if (report.getReportType().equals("Maintenance report")) {
            List<Maintenance> maintenanceData = performanceService.getMaintenanceReportData(report.getVehicle() != null ? report.getVehicle().getVehicleId() : null, report.getStartDate(), report.getEndDate());
            document.add(new Paragraph("\n--- Maintenance Report Details ---\n"));
            document.add(new Paragraph("\n"));
            PdfPTable maintenanceTable = new PdfPTable(4); // 4 columns for Maintenance report
            maintenanceTable.setWidthPercentage(100);
            maintenanceTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
            maintenanceTable.addCell(new PdfPCell(new Paragraph("Description")));
            maintenanceTable.addCell(new PdfPCell(new Paragraph("Scheduled Date")));
            maintenanceTable.addCell(new PdfPCell(new Paragraph("Status")));

            for (Maintenance maintenance : maintenanceData) {
                maintenanceTable.addCell(maintenance.getVehicle().getRegistrationNumber());
                maintenanceTable.addCell(maintenance.getDescription());
                maintenanceTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(maintenance.getScheduledDate()));
                maintenanceTable.addCell(maintenance.getStatus());
            }
            document.add(maintenanceTable);

        } else if (report.getReportType().equals("All reports")) {
            // Fetch all report data
            Map<String, List<?>> allReportsData = performanceService.getAllReportsData(report.getVehicle() != null ? report.getVehicle().getVehicleId() : null, report.getStartDate(), report.getEndDate());

            // Add Fuel Reports
            List<Fuel> fuelData = (List<Fuel>) allReportsData.get("fuelReports");
            document.add(new Paragraph("\n--- Fuel Report Details ---\n"));

            if (!fuelData.isEmpty()) {
                PdfPTable fuelTable = new PdfPTable(4); // 4 columns for Fuel report
                fuelTable.setWidthPercentage(100);
                fuelTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
                fuelTable.addCell(new PdfPCell(new Paragraph("Date")));
                fuelTable.addCell(new PdfPCell(new Paragraph("Quantity")));
                fuelTable.addCell(new PdfPCell(new Paragraph("Cost")));
                for (Fuel fuel : fuelData) {
                    fuelTable.addCell(fuel.getVehicle().getRegistrationNumber());
                    fuelTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(fuel.getDate()));
                    fuelTable.addCell(String.valueOf(fuel.getFuelQuantity()));
                    fuelTable.addCell(String.valueOf(fuel.getCost()));
                }
                document.add(fuelTable);
                document.add(new Paragraph("\n")); // Add a line break for spacing
            }

            // Add Trips Reports
            List<Trip> tripsData = (List<Trip>) allReportsData.get("tripsReports");
            document.add(new Paragraph("\n--- Trips Report Details ---\n"));

            if (!tripsData.isEmpty()) {
                PdfPTable tripsTable = new PdfPTable(6); // 6 columns for Trips report
                tripsTable.setWidthPercentage(100);
                tripsTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
                tripsTable.addCell(new PdfPCell(new Paragraph("Driver ID")));
                tripsTable.addCell(new PdfPCell(new Paragraph("Start Location")));
                tripsTable.addCell(new PdfPCell(new Paragraph("Start Time")));
                tripsTable.addCell(new PdfPCell(new Paragraph("End Location")));
                tripsTable.addCell(new PdfPCell(new Paragraph("End Time")));
                for (Trip trip : tripsData) {
                    tripsTable.addCell(trip.getVehicle().getRegistrationNumber());
                    tripsTable.addCell(String.valueOf(trip.getDriverId()));
                    tripsTable.addCell(trip.getStartLocation());
                    tripsTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(trip.getStartTime()));
                    tripsTable.addCell(trip.getEndLocation());
                    tripsTable.addCell(trip.getEndTime() != null ? new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(trip.getEndTime()) : "N/A");
                }
                document.add(tripsTable);
                document.add(new Paragraph("\n")); // Add a line break for spacing
            }

            // Add Maintenance Reports
            List<Maintenance> maintenanceData = (List<Maintenance>) allReportsData.get("maintenanceReports");
            document.add(new Paragraph("\n--- Maintenance Report Details ---\n"));

            if (!maintenanceData.isEmpty()) {
                PdfPTable maintenanceTable = new PdfPTable(4); // 4 columns for Maintenance report
                maintenanceTable.setWidthPercentage(100);
                maintenanceTable.addCell(new PdfPCell(new Paragraph("Vehicle")));
                maintenanceTable.addCell(new PdfPCell(new Paragraph("Description")));
                maintenanceTable.addCell(new PdfPCell(new Paragraph("Scheduled Date")));
                maintenanceTable.addCell(new PdfPCell(new Paragraph("Status")));
                for (Maintenance maintenance : maintenanceData) {
                    maintenanceTable.addCell(maintenance.getVehicle().getRegistrationNumber());
                    maintenanceTable.addCell(maintenance.getDescription());
                    maintenanceTable.addCell(new SimpleDateFormat("dd-MMM-yyyy HH:mm").format(maintenance.getScheduledDate()));
                    maintenanceTable.addCell(maintenance.getStatus());
                }
                document.add(maintenanceTable);
            }
        }

        document.close();

        try (OutputStream os = response.getOutputStream()) {
            baos.writeTo(os);
        }
    }

    // This method shows the form pre-filled with data for editing
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        // model.addAttribute("stats", performanceService.getDashboardStatistics()); // Removed as per request
        model.addAttribute("reports", performanceService.getAllReports());
        model.addAttribute("allVehicles", vehicleService.getAllVehicles());
        // Find the report to edit and pass it to the form
        model.addAttribute("newReport", performanceService.findReportById(id));
        return "performance";
    }

    @PostMapping("/delete/{id}")
    public String deleteReport(@PathVariable("id") Integer id, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null || !(boolean) session.getAttribute("loggedInUser")) {
            return "redirect:/"; // Redirect to login if not logged in
        }
        performanceService.deleteReport(id);
        return "redirect:/performance";
    }
}