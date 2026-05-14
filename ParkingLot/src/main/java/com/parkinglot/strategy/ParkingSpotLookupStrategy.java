package com.parkinglot.strategy;

import com.parkinglot.entity.ParkingSpot;
import java.util.List;

public interface ParkingSpotLookupStrategy {

  ParkingSpot selectSpot(List<ParkingSpot> spots);
}
