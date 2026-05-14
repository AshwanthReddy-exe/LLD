package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

public class FixedPricingStrategy
    implements PricingStrategy {

  private final double fixedPrice;

  public FixedPricingStrategy(
      double fixedPrice) {

    this.fixedPrice = fixedPrice;
  }

  @Override
  public double calculatePrice(
      Ticket ticket) {

    return fixedPrice;
  }
}
