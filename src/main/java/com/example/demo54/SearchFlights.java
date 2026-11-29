package com.example.demo54;

import java.time.LocalDate;

public class SearchFlights {
    private String departureCity;
    private String destination;
    private int noOfPassenger;
    private LocalDate departureDate;
    private LocalDate returnDate;

    public SearchFlights(String departureCity, String destination, int noOfPassenger, LocalDate departureDate, LocalDate returnDate) {
        this.departureCity = departureCity;
        this.destination = destination;
        this.noOfPassenger = noOfPassenger;
        this.departureDate = departureDate;
        this.returnDate = returnDate;
    }

    public String getDepartureCity() {
        return departureCity;
    }

    public String getDestination() {
        return destination;
    }

    public int getNoOfPassenger() {
        return noOfPassenger;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setNoOfPassenger(int noOfPassenger) {
        this.noOfPassenger = noOfPassenger;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "SearchFlights{" +
                "departureCity='" + departureCity + '\'' +
                ", destination='" + destination + '\'' +
                ", noOfPassenger=" + noOfPassenger +
                ", departureDate=" + departureDate +
                ", returnDate=" + returnDate +
                '}';
    }
}
