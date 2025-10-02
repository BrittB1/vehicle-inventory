package com.pluralsight;

public class Vehicle {
    private long vehicleId;
    private String make;
    private String model;
    private String color;
    private int odometerReading;
    private float price;

    public Vehicle(long vehicleId, String make, String model, String color, int odometerReading, float price) {
        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.odometerReading = odometerReading;
        this.price = price;
    }

    public void setVehicleId(long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setOdometerReading(int odometerReading) {
        this.odometerReading = odometerReading;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public long getVehicleId() {
        return vehicleId;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getOdometerReading() {
        return odometerReading;
    }

    public float getPrice() {
        return price;
    }
}

