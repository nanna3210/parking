package com.example.parkingLot.parking.strategies;

import com.example.parkingLot.parking.entities.Level;
import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.entities.VehicleType;

import java.util.List;
import java.util.Optional;

public interface SpotSelectionStrategy {
	Optional < ParkingSpot > findSpot( VehicleType type, List < Level > levels);
}