package com.example.parkingLot.parking.strategies;

import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.RateCard;
import com.example.parkingLot.parking.entities.Ticket;

public interface PricingStrategy {
	double calculate( Ticket ticket, RateCard rateCard, ParkingSpot spot);
}