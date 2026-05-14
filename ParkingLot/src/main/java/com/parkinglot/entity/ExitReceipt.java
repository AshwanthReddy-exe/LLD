package com.parkinglot.entity;

public class ExitReceipt {

  private final String vehicleNumber;

  private final String spotId;

  private final double amount;

  public ExitReceipt(
      String vehicleNumber,
      String spotId,
      double amount) {

    this.vehicleNumber = vehicleNumber;
    this.spotId = spotId;
    this.amount = amount;
  }

  public String getVehicleNumber() {
    return vehicleNumber;
  }

  public String getSpotId() {
    return spotId;
  }

  public double getAmount() {
    return amount;
  }
}
