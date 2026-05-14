package com.parkinglot.manager;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.pricing.PricingStrategy;
import com.parkinglot.strategy.ParkingSpotLookupStrategy;

import java.util.List;

public class FourWheelerManager
    extends ParkingSpotManager {

  public FourWheelerManager(
      List<ParkingSpot> spots,
      ParkingSpotLookupStrategy strategy,
      PricingStrategy pricingStrategy) {

    super(
        spots,
        strategy,
        pricingStrategy);
  }
}
