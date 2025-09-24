package com.tfms.Transportation_fleet_management_system.entity;

import java.util.Date;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@Entity
@Data
@Table(name = "Maintenance")
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int maintenanceId;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "vehicleId", nullable = false)
    private Vehicle vehicle;

    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date scheduledDate;
    
    private String status;
}