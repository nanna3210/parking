package com.example.parkingLot.parking.entities;

import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
public class DisplayBoard {
	private Map <SpotType, Integer> freeSpots = new HashMap <> ();
	
	public void update( List < ParkingSpot > spots) {
		freeSpots = spots.stream()
				.filter(s -> !s.isOccupied())
				.collect( Collectors.groupingBy(ParkingSpot::getType, Collectors.counting()))
				.entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().intValue()));
	}
}