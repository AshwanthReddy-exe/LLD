package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

public interface PricingStrategy {

  double calculatePrice(Ticket ticket);
}
