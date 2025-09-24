package com.tfms.Transportation_fleet_management_system.entity;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.Data;

@Entity
@Data
@Table(name = "Trip")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int tripId;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "vehicleId", nullable = false)
    private Vehicle vehicle;

	@Min(value = 100000, message = "Driver ID must be a 6-digit number")
    @Max(value = 999999, message = "Driver ID must be a 6-digit number")
	private Integer driverId;

    private String startLocation;
    private String endLocation;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private Date startTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private Date endTime;

    private String status = "Scheduled"; // Default status

}