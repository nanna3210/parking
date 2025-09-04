package com.example.parkingLot.parking.entities;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Data
@Getter
@Setter
public class Ticket {
	private String id = UUID.randomUUID().toString();
	private String vehiclePlate;
	private String  spotId;
	private Instant entryTime = Instant.now();
	private Instant exitTime;
	private TicketStatus status = TicketStatus.OPEN;
	private double amount;
}