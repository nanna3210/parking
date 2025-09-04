package com.example.parkingLot.parking.entities;

import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class RateCard {
	private Map <SpotType, Double>      hourlyRates       = new HashMap <> ();
	private Map<SpotType, List <Slab> > slabs             = new HashMap<>();
	private double                      weekendMultiplier = 1.2;
	private int                       graceMinutes      = 15;
	
	@Data
	public static class Slab {
		private int startHour;
		private int endHour;
		private double rate;
	}
}