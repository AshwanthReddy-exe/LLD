package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricingStrategy
    implements PricingStrategy {

  private final double hourlyRate;

  public HourlyPricingStrategy(
      double hourlyRate) {

    this.hourlyRate = hourlyRate;
  }

  @Override
  public double calculatePrice(
      Ticket ticket) {

    long hours = Duration.between(
        ticket.getEntryTime(),
        LocalDateTime.now())
        .toHours();

    if (hours == 0) {
      hours = 1;
    }

    return hours * hourlyRate;
  }
}
