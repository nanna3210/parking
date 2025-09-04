package com.example.parkingLot.parking.service;

import com.example.parkingLot.parking.entities.Payment;
import com.example.parkingLot.parking.entities.PaymentMethod;
import com.example.parkingLot.parking.entities.PaymentStatus;
import com.example.parkingLot.parking.strategies.CardProcessor;
import com.example.parkingLot.parking.strategies.PaymentProcessor;
import com.example.parkingLot.parking.strategies.PaymentRequest;
import com.example.parkingLot.parking.strategies.PaymentResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {
	private final Map <PaymentMethod, PaymentProcessor > processors = new HashMap <> ();
	
	@Autowired
	public PaymentService( CardProcessor cardProcessor) {
		processors.put( PaymentMethod.CARD, cardProcessor);
		// Add other processors (UPI, Cash) as needed
	}
	
	public Payment initiate(String ticketId, PaymentMethod method, double amount) {
		Payment payment = new Payment ();
		payment.setTicketId(ticketId);
		payment.setMethod(method);
		payment.setAmount(amount);
		PaymentProcessor processor = processors.get(method);
		if (processor == null) {
			throw new IllegalArgumentException("Unsupported payment method: " + method);
		}
		PaymentResult result = processor.charge(new PaymentRequest (amount, method));
		payment.setStatus(result.isSuccess() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
		return payment;
	}
}