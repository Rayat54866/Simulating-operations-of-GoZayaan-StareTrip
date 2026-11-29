package com.example.demo54;

import java.time.LocalDate;

public class ViewUpcomingFlightBooking {
    private String flightNumber;
    private String route;
    private LocalDate departureDate;
    private int bookedSeats;
    private String bookingStatus;
    private String passengerInformation;
    private String bookingReference;

    public ViewUpcomingFlightBooking(String flightNumber, String route, LocalDate departureDate, int bookedSeats, String bookingStatus, String passengerInformation, String bookingReference) {
        this.flightNumber = flightNumber;
        this.route = route;
        this.departureDate = departureDate;
        this.bookedSeats = bookedSeats;
        this.bookingStatus = bookingStatus;
        this.passengerInformation = passengerInformation;
        this.bookingReference = bookingReference;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getRoute() {
        return route;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public String getPassengerInformation() {
        return passengerInformation;
    }

    public String getBookingReference() {
        return bookingReference;
    }


    @Override
    public String toString() {
        return "ViewUpcomingFlightBooking{" +
                "flightNumber='" + flightNumber + '\'' +
                ", route='" + route + '\'' +
                ", departureDate=" + departureDate +
                ", bookedSeats=" + bookedSeats +
                ", bookingStatus='" + bookingStatus + '\'' +
                ", passengerInformation='" + passengerInformation + '\'' +
                ", bookingReference='" + bookingReference + '\'' +
                '}';
    }
}
