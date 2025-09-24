package com.tfms.Transportation_fleet_management_system.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
@Table(name = "Vehicle")
public class Vehicle {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicleId") // Add this line
    private int vehicleId;
    @Pattern(regexp = "^[A-Za-z]{2}\\d{2}[A-Za-z]{2}\\d{4}$", message = "Registration number must follow the pattern: 2 letters, 2 digits, 2 letters, 4 digits (e.g., AB12CD3456)")
	private String registrationNumber;
	private int capacity;
	private String status;
	private Date lastServicedDate;

}