package com.example.parkingLot.parking.strategies;

import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.RateCard;
import com.example.parkingLot.parking.entities.Ticket;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
@Component
public class FlatHourly implements PricingStrategy {
	@Override
	public double calculate( Ticket ticket, RateCard rateCard, ParkingSpot spot) {
		long hours = ChronoUnit.HOURS.between(ticket.getEntryTime(), Instant.now());
		hours = Math.max(1, hours); // Minimum 1 hour
		double rate = rateCard.getHourlyRates().getOrDefault(spot.getType(), spot.getHourlyRate());
		boolean isWeekend = Instant.now().atZone(java.time.ZoneId.systemDefault()).getDayOfWeek().getValue() >= 6;
		return hours * rate * (isWeekend ? rateCard.getWeekendMultiplier() : 1.0);
	}
}