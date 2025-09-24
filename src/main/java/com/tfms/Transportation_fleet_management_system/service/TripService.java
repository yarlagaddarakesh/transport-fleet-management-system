package com.tfms.Transportation_fleet_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import com.tfms.Transportation_fleet_management_system.entity.Trip;
import com.tfms.Transportation_fleet_management_system.repository.TripRepository;

import jakarta.persistence.EntityNotFoundException;

//In your TripService.java class

@Service
public class TripService {

 @Autowired
 private TripRepository tripRepository;

 public List<Trip> getAllTrips() {
     return tripRepository.findAll(Sort.by(Sort.Direction.DESC, "tripId"));
 }

 // RENAMED from addTrip to handle both creating and updating
 public Trip saveTrip(Trip trip) {
     return tripRepository.save(trip);
 }
 
 // ADD THIS METHOD to find a trip for the edit form
 public Trip getTripById(Integer id) {
     return tripRepository.findById(id)
             .orElseThrow(() -> new EntityNotFoundException("Trip not found with id: " + id));
 }
 
 public void deleteTrip(Integer tripId) {
     if (!tripRepository.existsById(tripId)) {
         throw new EntityNotFoundException("Trip with ID " + tripId + " not found.");
     }
     tripRepository.deleteById(tripId);
 }
}