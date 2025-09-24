package com.tfms.Transportation_fleet_management_system.entity;

import java.util.Date;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@Entity
@Data
@Table(name = "Performance")
public class Performance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int performanceId;

    private String reportType;
    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    @Temporal(TemporalType.TIMESTAMP)
    private Date generatedOn;

    // ADD THIS RELATIONSHIP - A report can optionally be linked to one vehicle
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = true) // nullable=true makes it optional
    private Vehicle vehicle;
}