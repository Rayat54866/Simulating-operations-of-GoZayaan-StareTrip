package com.example;

import java.io.Serializable;

public class CustomerProfile implements Serializable {
    private String customerID;
    private String fullName;
    private String phoneNumber;
    private String passportOrNID;

    public CustomerProfile(String customerID, String fullName, String phoneNumber, String passportOrNID) {
        this.customerID = customerID;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.passportOrNID = passportOrNID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassportOrNID() {
        return passportOrNID;
    }

    public void setPassportOrNID(String passportOrNID) {
        this.passportOrNID = passportOrNID;
    }
}
