package com.parkinglot.repository;

import com.parkinglot.entity.Ticket;

public interface TicketRepository {

  void save(Ticket ticket);

  Ticket findByVehicleNumber(String vehicleNumber);

  void remove(String vehicleNumber);
}
