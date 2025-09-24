package com.tfms.Transportation_fleet_management_system.entity;

import java.math.BigDecimal;
import java.util.Date; // <-- IMPORTANT: Make sure you are using java.util.Date

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat; // <-- STEP 1: Import this annotation

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Data
public class Fuel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int fuelId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicleId", nullable = false)
    @JsonIgnore
    private Vehicle vehicle;

    // STEP 2: Add the annotation here
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private BigDecimal fuelQuantity;
    private BigDecimal cost;
}