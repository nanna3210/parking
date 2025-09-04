package com.example.parkingLot.parking.entities;

import com.example.parkingLot.parking.entities.spot.ParkingSpot;
import com.example.parkingLot.parking.strategies.SpotSelectionStrategy;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Data
public class Level {
	private String              id;
	private List< ParkingSpot > spots        = new ArrayList <> ();
	private DisplayBoard        displayBoard = new DisplayBoard();
	
	public synchronized Optional <ParkingSpot> findSpot( SpotSelectionStrategy strategy, VehicleType type) {
		return strategy.findSpot(type, List.of(this));
	}
	
	public void updateDisplayBoard() {
		displayBoard.update(spots);
	}
}