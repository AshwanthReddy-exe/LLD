package com.parkinglot.factory;

import com.parkinglot.entity.Vehicle;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.manager.ParkingSpotManager;

import java.util.Map;

public class ParkingSpotManagerFactory {

  private final Map<VehicleType, ParkingSpotManager> managerMap;

  public ParkingSpotManagerFactory(
      Map<VehicleType, ParkingSpotManager> managerMap) {

    this.managerMap = managerMap;
  }

  public ParkingSpotManager getManager(Vehicle vehicle) {
    return managerMap.get(vehicle.getVehicleType());
  }
}
