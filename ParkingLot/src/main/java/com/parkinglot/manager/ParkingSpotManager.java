package com.parkinglot.manager;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.pricing.PricingStrategy;
import com.parkinglot.strategy.ParkingSpotLookupStrategy;

import java.util.List;

public abstract class ParkingSpotManager {

  private final List<ParkingSpot> spots;

  private final ParkingSpotLookupStrategy parkingSpotLookupStrategy;

  private final PricingStrategy pricingStrategy;

  protected ParkingSpotManager(
      List<ParkingSpot> spots,
      ParkingSpotLookupStrategy parkingSpotLookupStrategy,
      PricingStrategy pricingStrategy) {

    this.spots = spots;
    this.parkingSpotLookupStrategy = parkingSpotLookupStrategy;

    this.pricingStrategy = pricingStrategy;
  }

  public ParkingSpot allocateSpot() {

    ParkingSpot spot = parkingSpotLookupStrategy
        .selectSpot(spots);

    if (spot == null) {
      return null;
    }

    spot.occupySpot();

    return spot;
  }

  public void releaseSpot(
      ParkingSpot spot) {

    spot.releaseSpot();
  }

  public boolean hasFreeSpot() {

    return spots.stream()
        .anyMatch(ParkingSpot::isSpotFree);
  }

  public double calculatePrice(
      Ticket ticket) {

    return pricingStrategy
        .calculatePrice(ticket);
  }
}
