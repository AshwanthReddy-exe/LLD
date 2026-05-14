package com.parkinglot.repository;

import com.parkinglot.entity.Ticket;

import java.util.HashMap;
import java.util.Map;

public class InMemoryTicketRepository
    implements TicketRepository {

  private final Map<String, Ticket> tickets;

  public InMemoryTicketRepository() {
    this.tickets = new HashMap<>();
  }

  @Override
  public void save(Ticket ticket) {

    String vehicleNumber = ticket.getVehicle()
        .getVehicleNumber();

    tickets.put(vehicleNumber, ticket);
  }

  @Override
  public Ticket findByVehicleNumber(
      String vehicleNumber) {

    return tickets.get(vehicleNumber);
  }

  @Override
  public void remove(String vehicleNumber) {
    tickets.remove(vehicleNumber);
  }
}
