package com.example;

import java.io.Serializable;

public class TourPackage implements Serializable {
    private String packageID;
    private String packageName;
    private String destination;
    private double price;
    private int availableSlots;

    public TourPackage(String packageID, String packageName, String destination, double price, int availableSlots) {
        this.packageID = packageID;
        this.packageName = packageName;
        this.destination = destination;
        this.price = price;
        this.availableSlots = availableSlots;
    }

    public String getPackageID() {
        return packageID;
    }

    public void setPackageID(String packageID) {
        this.packageID = packageID;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(int availableSlots) {
        this.availableSlots = availableSlots;
    }
}
