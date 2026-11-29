package com.example.demo54;

public class ViewPassengerInformation {
    private String flightNumber;
    private String passengerName;
    private int passengerAge;
    private String contactDetails;
    private String bookingReference;

    public ViewPassengerInformation(String flightNumber, String passengerName, int passengerAge, String contactDetails, String bookingReference) {
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.passengerAge = passengerAge;
        this.contactDetails = contactDetails;
        this.bookingReference = bookingReference;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getPassengerAge() {
        return passengerAge;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    @Override
    public String toString() {
        return "ViewPassengerInformation{" +
                "flightNumber='" + flightNumber + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", passengerAge=" + passengerAge +
                ", contactDetails='" + contactDetails + '\'' +
                ", bookingReference='" + bookingReference + '\'' +
                '}';
    }
}
