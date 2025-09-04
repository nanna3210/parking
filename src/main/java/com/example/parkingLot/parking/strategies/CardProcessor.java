package com.example.parkingLot.parking.strategies;

import org.springframework.stereotype.Component;

@Component
public class CardProcessor implements PaymentProcessor {
	@Override
	public PaymentResult charge(PaymentRequest req) {
		return new PaymentResult(true, "Card payment successful");
	}
}