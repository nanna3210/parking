package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;

public class LargeSpot extends ParkingSpot {
	public LargeSpot(String id) {
		super(id, SpotType.LARGE);
	}

	public LargeSpot(String id, Level level) {
		super(id, SpotType.LARGE, level);
	}

	@Override
	public double getHourlyRate() {
		return 15.0;
	}
}