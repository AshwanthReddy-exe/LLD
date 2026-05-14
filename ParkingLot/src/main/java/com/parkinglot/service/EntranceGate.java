package com.parkinglot.service;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;
import com.parkinglot.factory.ParkingSpotManagerFactory;
import com.parkinglot.manager.ParkingSpotManager;
import com.parkinglot.repository.TicketRepository;

public class EntranceGate {

  private final ParkingSpotManagerFactory factory;
  private final TicketRepository ticketRepository;

  public EntranceGate(
      ParkingSpotManagerFactory factory,
      TicketRepository ticketRepository) {

    this.factory = factory;
    this.ticketRepository = ticketRepository;
  }

  public Ticket enter(Vehicle vehicle) {

    ParkingSpotManager manager = factory.getManager(vehicle);

    ParkingSpot spot = manager.allocateSpot();

    if (spot == null) {
      return null;
    }

    Ticket ticket = new Ticket(vehicle, spot);

    ticketRepository.save(ticket);

    return ticket;
  }
}
