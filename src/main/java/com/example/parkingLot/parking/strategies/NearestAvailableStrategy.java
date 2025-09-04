package com.example.parkingLot.parking.strategies;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.SpotType;
import com.example.parkingLot.parking.entities.VehicleType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class NearestAvailableStrategy implements SpotSelectionStrategy {
	@Override
	public Optional< ParkingSpot > findSpot( VehicleType type, List <Level> levels) {
		for ( Level level : levels) {
			Optional<ParkingSpot> spot = level.getSpots().stream()
					.filter(s -> !s.isOccupied() && isCompatible(type, s.getType()))
					.findFirst();
			if (spot.isPresent()) {
				return spot;
			}
		}
		return Optional.empty();
	}
	
	private boolean isCompatible(VehicleType vType, SpotType sType) {
		return switch (vType) {
			case MOTORCYCLE -> sType == SpotType.MOTORCYCLE || sType == SpotType.COMPACT;
			case CAR -> sType == SpotType.COMPACT || sType == SpotType.LARGE;
			case EV_CAR -> sType == SpotType.EV || sType == SpotType.COMPACT || sType == SpotType.LARGE;
			case TRUCK -> sType == SpotType.LARGE;
			default -> false;
		};
	}
}