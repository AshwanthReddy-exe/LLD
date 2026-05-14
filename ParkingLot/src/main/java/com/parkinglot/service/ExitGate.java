package com.parkinglot.service;

import com.parkinglot.entity.ExitReceipt;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

import com.parkinglot.factory.ParkingSpotManagerFactory;

import com.parkinglot.manager.ParkingSpotManager;

import com.parkinglot.repository.TicketRepository;

public class ExitGate {

  private final ParkingSpotManagerFactory factory;

  private final TicketRepository ticketRepository;

  public ExitGate(
      ParkingSpotManagerFactory factory,
      TicketRepository ticketRepository) {

    this.factory = factory;
    this.ticketRepository = ticketRepository;
  }

  public ExitReceipt exit(
      Vehicle vehicle) {

    Ticket ticket = ticketRepository
        .findByVehicleNumber(
            vehicle.getVehicleNumber());

    if (ticket == null) {
      return null;
    }

    ParkingSpotManager manager = factory.getManager(vehicle);

    double amount = manager.calculatePrice(ticket);

    manager.releaseSpot(
        ticket.getSpot());

    ticketRepository.remove(
        vehicle.getVehicleNumber());

    return new ExitReceipt(
        vehicle.getVehicleNumber(),
        ticket.getSpot().getSpotId(),
        amount);
  }
}
