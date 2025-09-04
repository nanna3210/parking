package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;

public class EVSpot extends ParkingSpot {
	public EVSpot(String id) {
		super(id, SpotType.EV);
	}

	public EVSpot(String id, Level level) {
		super(id, SpotType.EV, level);
	}

	@Override
	public double getHourlyRate() {
		return 12.0;
	}
}