package com.tfms.Transportation_fleet_management_system.entity;

import lombok.Data;

@Data
public class DashboardStatsDTO {
    private long availableVehicles;
    private long inUseVehicles;
    private long todaysTrips;
    private long scheduledMaintenance;
}
