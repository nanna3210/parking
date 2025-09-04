package com.example.parkingLot.parking.entities;

import com.example.parkingLot.parking.entities.spot.*;
import com.example.parkingLot.parking.service.PaymentService;
import com.example.parkingLot.parking.service.TicketService;
import com.example.parkingLot.parking.strategies.PricingStrategy;
import com.example.parkingLot.parking.strategies.SpotSelectionStrategy;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Data
public class ParkingLot {
	private List<Level> levels = new ArrayList<>();
	private RateCard rateCard = new RateCard();
	private final SpotSelectionStrategy spotSelector;
	private final PricingStrategy pricingStrategy;
	private final TicketService ticketService;
	private final PaymentService paymentService;

	@Autowired
	public ParkingLot(SpotSelectionStrategy spotSelector, PricingStrategy pricingStrategy,
			TicketService ticketService, PaymentService paymentService) {
		this.spotSelector = spotSelector;
		this.pricingStrategy = pricingStrategy;
		this.ticketService = ticketService;
		this.paymentService = paymentService;
	}

	@PostConstruct
	public void init() {
		// Initialize levels and spots
		Level level1 = new Level();
		level1.setId("L1");

		// Create spots and assign them to the level
		MotorcycleSpot motorcycleSpot = new MotorcycleSpot("M1", level1);
		CompactSpot    compactSpot    = new CompactSpot("C1", level1);
		EVSpot          evSpot          = new EVSpot("EV1", level1);
		LargeSpot       largeSpot       = new LargeSpot("L2", level1);
		HandicappedSpot handicappedSpot = new HandicappedSpot("H1", level1);

		level1.getSpots().add(motorcycleSpot);
		level1.getSpots().add(compactSpot);
		level1.getSpots().add(evSpot);
		level1.getSpots().add(largeSpot);
		level1.getSpots().add(handicappedSpot);

		level1.updateDisplayBoard();
		levels.add(level1);

		// Initialize rate card
		rateCard.getHourlyRates().put(SpotType.MOTORCYCLE, 5.0);
		rateCard.getHourlyRates().put(SpotType.COMPACT, 10.0);
		rateCard.getHourlyRates().put(SpotType.LARGE, 15.0);
		rateCard.getHourlyRates().put(SpotType.EV, 12.0);
		rateCard.getHourlyRates().put(SpotType.HANDICAPPED, 8.0);
	}

	public Optional<ParkingSpot> findSpot(VehicleType type) {
		return spotSelector.findSpot(type, levels);
	}

	public ParkingSpot getSpotById(String spotId) {
		return levels.stream()
				.flatMap(l -> l.getSpots().stream())
				.filter(s -> s.getId().equals(spotId))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Spot not found"));
	}

	public Map<String, Map<SpotType, Integer>> getAvailability() {
		return levels.stream()
				.collect(Collectors.toMap(Level::getId, l -> l.getDisplayBoard().getFreeSpots()));
	}
}