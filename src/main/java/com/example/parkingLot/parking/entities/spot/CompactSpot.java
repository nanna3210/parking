package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;

public class CompactSpot extends ParkingSpot {
	public CompactSpot(String id) {
		super(id, SpotType.COMPACT);
	}

	public CompactSpot(String id, Level level) {
		super(id, SpotType.COMPACT, level);
	}

	@Override
	public double getHourlyRate() {
		return 10.0;
	}
}
