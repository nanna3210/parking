package com.example.parkingLot.parking.entities.vehicle;

import com.example.parkingLot.parking.entities.VehicleType;

public class Motorcycle extends Vehicle {
	public Motorcycle() {
		super();
		setType( VehicleType.MOTORCYCLE);
	}

	public Motorcycle(String plateNumber) {
		super(plateNumber, VehicleType.MOTORCYCLE);
	}
}