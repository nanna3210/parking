package com.example.parkingLot.parking.service;

import com.example.parkingLot.parking.entities.ParkingLot;
import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.vehicle.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AllocationService {
	private final ParkingLot parkingLot;
	
	@Autowired
	public AllocationService( ParkingLot parkingLot) {
		this.parkingLot = parkingLot;
	}
	
	public synchronized ParkingSpot allocate( Vehicle vehicle) {
		Optional <ParkingSpot> spotOpt = parkingLot.findSpot(vehicle.getType());
		if (spotOpt.isEmpty()) {
			throw new IllegalStateException("No spot available for " + vehicle.getType());
		}
		ParkingSpot spot = spotOpt.get();
		String ticketId = java.util.UUID.randomUUID().toString();
		spot.occupy(ticketId);
		spot.getLevel().updateDisplayBoard();
		return spot;
	}
	
	public synchronized void release(String spotId) {
		ParkingSpot spot = parkingLot.getSpotById(spotId);
		spot.vacate();
		spot.getLevel().updateDisplayBoard();
	}
}