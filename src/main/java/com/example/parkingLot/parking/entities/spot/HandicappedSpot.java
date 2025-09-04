package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;

public class HandicappedSpot extends ParkingSpot {
	public HandicappedSpot(String id) {
		super(id, SpotType.HANDICAPPED);
	}

	public HandicappedSpot(String id, Level level) {
		super(id, SpotType.HANDICAPPED, level);
	}

	@Override
	public double getHourlyRate() {
		return 8.0;
	}
}