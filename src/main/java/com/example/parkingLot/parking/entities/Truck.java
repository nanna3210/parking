package com.example.parkingLot.parking.entities;

import com.example.parkingLot.parking.entities.vehicle.Vehicle;

public class Truck extends Vehicle {
	public Truck() {
		super();
		setType(VehicleType.TRUCK);
	}

	public Truck(String plateNumber) {
		super(plateNumber, VehicleType.TRUCK);
	}
}