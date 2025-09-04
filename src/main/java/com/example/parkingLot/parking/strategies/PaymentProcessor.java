package com.example.parkingLot.parking.strategies;

public interface PaymentProcessor {
	PaymentResult charge(PaymentRequest req);
}