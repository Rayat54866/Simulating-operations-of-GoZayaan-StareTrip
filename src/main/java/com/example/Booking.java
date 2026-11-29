package com.example;

import java.io.Serializable;

public class Booking implements Serializable {
    private String bookingID;
    private String customerID;
    private String packageID;
    private String travelDate;
    private double totalAmount;
    private String status;

    public Booking(String bookingID, String customerID, String packageID, String travelDate, double totalAmount, String status) {
        this.bookingID = bookingID;
        this.customerID = customerID;
        this.packageID = packageID;
        this.travelDate = travelDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getBookingID() {
        return bookingID;
    }

    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getPackageID() {
        return packageID;
    }

    public void setPackageID(String packageID) {
        this.packageID = packageID;
    }

    public String getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

