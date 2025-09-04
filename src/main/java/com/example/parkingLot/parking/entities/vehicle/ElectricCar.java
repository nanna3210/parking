package com.example.parkingLot.parking.entities.vehicle;

import com.example.parkingLot.parking.entities.VehicleType;

public class ElectricCar extends Vehicle {
	public ElectricCar() {
		super();
		setType( VehicleType.EV_CAR);
	}

	public ElectricCar(String plateNumber) {
		super(plateNumber, VehicleType.EV_CAR);
	}
}