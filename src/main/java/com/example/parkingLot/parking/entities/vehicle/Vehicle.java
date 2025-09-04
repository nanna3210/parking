package com.example.parkingLot.parking.entities.vehicle;

import com.example.parkingLot.parking.entities.Truck;
import com.example.parkingLot.parking.entities.VehicleType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
		@JsonSubTypes.Type(value = Car.class, name = "CAR"),
		@JsonSubTypes.Type(value = Motorcycle.class, name = "MOTORCYCLE"),
		@JsonSubTypes.Type(value = ElectricCar.class, name = "EV_CAR"),
		@JsonSubTypes.Type(value = Truck.class, name = "TRUCK")
})
public abstract class Vehicle {
	private String      plateNumber;
	private VehicleType type;

	public Vehicle(String plateNumber, VehicleType type) {
		this.plateNumber = plateNumber;
		this.type = type;
	}
}