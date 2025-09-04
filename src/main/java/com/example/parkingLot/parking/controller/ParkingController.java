package com.example.parkingLot.parking.controller;

import com.example.parkingLot.parking.entities.*;
import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.vehicle.Vehicle;
import com.example.parkingLot.parking.service.AllocationService;
import com.example.parkingLot.parking.service.PaymentService;
import com.example.parkingLot.parking.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping ("/api")
public class ParkingController {
	private final ParkingLot        parkingLot;
	private final AllocationService allocationService;
	private final TicketService  ticketService;
	private final PaymentService paymentService;
	
	@Autowired
	public ParkingController(ParkingLot parkingLot, AllocationService allocationService,
			TicketService ticketService, PaymentService paymentService) {
		this.parkingLot = parkingLot;
		this.allocationService = allocationService;
		this.ticketService = ticketService;
		this.paymentService = paymentService;
	}
	
	@PostMapping ("/entry")
	public ResponseEntity< Ticket > enter(@RequestBody Vehicle vehicle) {
		try {
			ParkingSpot spot   = allocationService.allocate(vehicle);
			Ticket      ticket = ticketService.openTicket(vehicle, spot);
			return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
		} catch (IllegalStateException e) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
		}
	}
	
	@PostMapping("/exit")
	public ResponseEntity< Payment > exit(@RequestBody Ticket ticket, @RequestParam PaymentMethod method) {
		try {
			Ticket storedTicket = ticketService.getTicket(ticket.getId());
			if (storedTicket == null || storedTicket.getStatus() != TicketStatus.OPEN) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
			}
			ParkingSpot spot = parkingLot.getSpotById(ticket.getSpotId());
			double amount = parkingLot.getPricingStrategy().calculate(storedTicket, parkingLot.getRateCard(), spot);
			Payment payment = paymentService.initiate(ticket.getId(), method, amount);
			if (payment.getStatus() == PaymentStatus.SUCCESS) {
				ticketService.closeTicket(ticket.getId(), Instant.now(), amount);
				allocationService.release(ticket.getSpotId());
				return ResponseEntity.ok(payment);
			}
			return ResponseEntity.status(HttpStatus.PAYMENT_REQUIRED).body(payment);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
	
	@GetMapping("/availability")
	public ResponseEntity<Map<String, Map <SpotType, Integer> >> getAvailability() {
		return ResponseEntity.ok(parkingLot.getAvailability());
	}
	
	@PostMapping("/lost-ticket")
	public ResponseEntity<Ticket> handleLostTicket(@RequestParam String plateNumber) {
		Ticket ticket = ticketService.findByPlate(plateNumber);
		if (ticket == null) {
			return ResponseEntity.status( HttpStatus.NOT_FOUND).body(null);
		}
		ticket = ticketService.markLost(ticket.getId());
		return ResponseEntity.ok(ticket);
	}
}