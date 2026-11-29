package com.example.demo54;

import java.time.LocalDate;
import java.time.LocalTime;

public class CancelFlight {
    private String flightNumber;
    private String route;
    private LocalDate departureDate;
    private String departureTime;
    private String flightStatus;
    private String affectedCustomerContactDetails;

    public CancelFlight(String flightNumber, String route, LocalDate departureDate, String departureTime, String flightStatus, String affectedCustomerContactDetails) {
        this.flightNumber = flightNumber;
        this.route = route;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.flightStatus = flightStatus;
        this.affectedCustomerContactDetails = affectedCustomerContactDetails;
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

    public String getDepartureTime() {
        return departureTime;
    }

    public String getFlightStatus() {
        return flightStatus;
    }

    public String getAffectedCustomerContactDetails() {
        return affectedCustomerContactDetails;
    }

    public void setFlightStatus(String flightStatus) {
        this.flightStatus = flightStatus;
    }

    @Override
    public String toString() {
        return "CancelFlight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", route='" + route + '\'' +
                ", departureDate=" + departureDate +
                ", departureTime=" + departureTime +
                ", flightStatus='" + flightStatus + '\'' +
                ", affectedCustomerContactDetails='" + affectedCustomerContactDetails + '\'' +
                '}';
    }
}
