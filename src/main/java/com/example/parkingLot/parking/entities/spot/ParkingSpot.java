package com.example.parkingLot.parking.entities.spot;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.SpotType;
import lombok.Data;

@Data
public abstract class ParkingSpot {
	private          String   id;
	private          SpotType type;
	private volatile boolean  occupied = false;
	private          String   currentTicketId;
	private          Level    level;

	public ParkingSpot(String id, SpotType type) {
		this.id = id;
		this.type = type;
	}

	public ParkingSpot(String id, SpotType type, Level level) {
		this.id = id;
		this.type = type;
		this.level = level;
	}

	public abstract double getHourlyRate();

	public synchronized void occupy(String ticketId) {
		if (!occupied) {
			this.occupied = true;
			this.currentTicketId = ticketId;
		} else {
			throw new IllegalStateException("Spot already occupied");
		}
	}

	public synchronized void vacate() {
		this.occupied = false;
		this.currentTicketId = null;
	}

}