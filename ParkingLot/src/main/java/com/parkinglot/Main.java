package com.parkinglot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.parkinglot.entity.ExitReceipt;
import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

import com.parkinglot.enums.VehicleType;

import com.parkinglot.factory.ParkingSpotManagerFactory;

import com.parkinglot.manager.FourWheelerManager;
import com.parkinglot.manager.ParkingSpotManager;
import com.parkinglot.manager.TwoWheelerManager;

import com.parkinglot.pricing.FixedPricingStrategy;
import com.parkinglot.pricing.HourlyPricingStrategy;
import com.parkinglot.pricing.PricingStrategy;

import com.parkinglot.repository.InMemoryTicketRepository;
import com.parkinglot.repository.TicketRepository;

import com.parkinglot.service.EntranceGate;
import com.parkinglot.service.ExitGate;

import com.parkinglot.strategy.FirstAvailableLookupStrategy;
import com.parkinglot.strategy.ParkingSpotLookupStrategy;

public class Main {

  public static void main(String[] args) {

    // =========================
    // CREATE PARKING SPOTS
    // =========================

    List<ParkingSpot> twoWheelerSpots = new ArrayList<>();

    twoWheelerSpots.add(
        new ParkingSpot("B1"));

    twoWheelerSpots.add(
        new ParkingSpot("B2"));

    List<ParkingSpot> fourWheelerSpots = new ArrayList<>();

    fourWheelerSpots.add(
        new ParkingSpot("C1"));

    fourWheelerSpots.add(
        new ParkingSpot("C2"));

    // =========================
    // CREATE LOOKUP STRATEGY
    // =========================

    ParkingSpotLookupStrategy strategy = new FirstAvailableLookupStrategy();

    // =========================
    // CREATE PRICING STRATEGIES
    // =========================

    PricingStrategy bikePricing = new HourlyPricingStrategy(20);

    PricingStrategy carPricing = new FixedPricingStrategy(100);

    // =========================
    // CREATE MANAGERS
    // =========================

    ParkingSpotManager twoManager = new TwoWheelerManager(
        twoWheelerSpots,
        strategy,
        bikePricing);

    ParkingSpotManager fourManager = new FourWheelerManager(
        fourWheelerSpots,
        strategy,
        carPricing);

    // =========================
    // CREATE FACTORY
    // =========================

    Map<VehicleType, ParkingSpotManager> managerMap = new HashMap<>();

    managerMap.put(
        VehicleType.TWO_WHEELER,
        twoManager);

    managerMap.put(
        VehicleType.FOUR_WHEELER,
        fourManager);

    ParkingSpotManagerFactory factory = new ParkingSpotManagerFactory(
        managerMap);

    // =========================
    // CREATE REPOSITORY
    // =========================

    TicketRepository ticketRepository = new InMemoryTicketRepository();

    // =========================
    // CREATE GATES
    // =========================

    EntranceGate entranceGate = new EntranceGate(
        factory,
        ticketRepository);

    ExitGate exitGate = new ExitGate(
        factory,
        ticketRepository);

    // =========================
    // CREATE VEHICLES
    // =========================

    Vehicle bike1 = new Vehicle(
        "TS09AB1234",
        VehicleType.TWO_WHEELER);

    Vehicle car1 = new Vehicle(
        "TS10XY5678",
        VehicleType.FOUR_WHEELER);

    // =========================
    // ENTER BIKE
    // =========================

    Ticket bikeTicket = entranceGate.enter(bike1);

    if (bikeTicket != null) {

      System.out.println(
          "Bike Parked!");

      System.out.println(
          "Spot: "
              + bikeTicket
                  .getSpot()
                  .getSpotId());

    } else {

      System.out.println(
          "No spot for bike");
    }

    System.out.println();

    // =========================
    // ENTER CAR
    // =========================

    Ticket carTicket = entranceGate.enter(car1);

    if (carTicket != null) {

      System.out.println(
          "Car Parked!");

      System.out.println(
          "Spot: "
              + carTicket
                  .getSpot()
                  .getSpotId());

    } else {

      System.out.println(
          "No spot for car");
    }

    System.out.println();

    // =========================
    // EXIT BIKE
    // =========================

    ExitReceipt bikeExit = exitGate.exit(bike1);

    if (bikeExit != null) {

      System.out.println(
          "Bike Exited!");

      System.out.println(
          "Freed Spot: "
              + bikeExit.getSpotId());

      System.out.println(
          "Amount: "
              + bikeExit.getAmount());

    } else {

      System.out.println(
          "Bike ticket not found");
    }

    System.out.println();

    // =========================
    // EXIT CAR
    // =========================

    ExitReceipt carExit = exitGate.exit(car1);

    if (carExit != null) {

      System.out.println(
          "Car Exited!");

      System.out.println(
          "Freed Spot: "
              + carExit.getSpotId());

      System.out.println(
          "Amount: "
              + carExit.getAmount());

    } else {

      System.out.println(
          "Car ticket not found");
    }
  }
}
