package com.example.parkingLot.parking.strategies;

import com.example.parkingLot.parking.entities.PaymentMethod;
import lombok.Data;

@Data
public class PaymentRequest {
	private double amount;
	private PaymentMethod method;
	
	public PaymentRequest(double amount, PaymentMethod method) {
		this.amount = amount;
		this.method = method;
	}
}