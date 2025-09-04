package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;

public class MotorcycleSpot extends ParkingSpot {
	public MotorcycleSpot(String id) {
		super(id, SpotType.MOTORCYCLE);
	}

	public MotorcycleSpot(String id, Level level) {
		super(id, SpotType.MOTORCYCLE, level);
	}

	@Override
	public double getHourlyRate() {
		return 5.0;
	}
}