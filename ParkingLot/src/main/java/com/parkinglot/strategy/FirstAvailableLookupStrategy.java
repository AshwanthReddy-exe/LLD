package com.parkinglot.strategy;

import com.parkinglot.entity.ParkingSpot;
import java.util.List;

public class FirstAvailableLookupStrategy implements ParkingSpotLookupStrategy {

  @Override
  public ParkingSpot selectSpot(List<ParkingSpot> spots) {
    for (ParkingSpot spot : spots) {
      if (spot.isSpotFree()) {
        return spot;
      }
    }
    return null;
  }
}
