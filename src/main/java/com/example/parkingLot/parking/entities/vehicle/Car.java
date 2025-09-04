package com.example.parkingLot.parking.entities.vehicle;

import com.example.parkingLot.parking.entities.VehicleType;

public class Car extends Vehicle {
	public Car() {
		super();
		setType( VehicleType.CAR);
	}

	public Car(String plateNumber) {
		super(plateNumber, VehicleType.CAR);
	}
}