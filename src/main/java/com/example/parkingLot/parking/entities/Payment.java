package com.example.parkingLot.parking.entities;

import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
public class Payment {
	private String id = UUID.randomUUID().toString();
	private String ticketId;
	private PaymentMethod method;
	private PaymentStatus status = PaymentStatus.INITIATED;
	private double  amount;
	private Instant timestamp = Instant.now();
}