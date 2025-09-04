package com.example.parkingLot.parking.service;

import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.Ticket;
import com.example.parkingLot.parking.entities.TicketStatus;
import com.example.parkingLot.parking.entities.vehicle.Vehicle;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class TicketService {
	private final Map <String, Ticket> tickets = new HashMap <> ();
	
	public Ticket openTicket( Vehicle vehicle, ParkingSpot spot) {
		// Check for existing open ticket for plate
		if (tickets.values().stream().anyMatch(t -> t.getVehiclePlate().equals(vehicle.getPlateNumber()) && t.getStatus() == TicketStatus.OPEN)) {
			throw new IllegalStateException("Vehicle already has an open ticket");
		}
		Ticket ticket = new Ticket();
		ticket.setVehiclePlate(vehicle.getPlateNumber());
		ticket.setSpotId(spot.getId());
		tickets.put(ticket.getId(), ticket);
		return ticket;
	}
	
	public Ticket closeTicket(String ticketId, Instant exitTime, double amount) {
		Ticket ticket = tickets.get(ticketId);
		if (ticket == null || ticket.getStatus() != TicketStatus.OPEN) {
			throw new IllegalStateException("Invalid or already closed ticket");
		}
		ticket.setExitTime(exitTime);
		ticket.setAmount(amount);
		ticket.setStatus(TicketStatus.PAID);
		return ticket;
	}
	
	public Ticket getTicket(String ticketId) {
		return tickets.getOrDefault(ticketId, null);
	}
	
	public Ticket findByPlate(String plateNumber) {
		return tickets.values().stream()
				.filter(t -> t.getVehiclePlate().equals(plateNumber) && t.getStatus() == TicketStatus.OPEN)
				.findFirst()
				.orElse(null);
	}
	
	public Ticket markLost(String ticketId) {
		Ticket ticket = tickets.get(ticketId);
		if (ticket == null) {
			throw new IllegalStateException("Ticket not found");
		}
		ticket.setStatus(TicketStatus.LOST);
		return ticket;
	}
}