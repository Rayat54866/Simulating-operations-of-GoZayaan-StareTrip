package com.example.demo54;

import java.time.LocalDate;

public class SearchHotels {
    private String destination;
    private String numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public SearchHotels(String destination, String numberOfGuests, LocalDate checkInDate, LocalDate checkOutDate) {
        this.destination = destination;
        this.numberOfGuests = numberOfGuests;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public String getDestination() {
        return destination;
    }

    public String getNumberOfGuests() {
        return numberOfGuests;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setNumberOfGuests(String numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    @Override
    public String toString() {
        return "SearchHotels{" +
                "destination='" + destination + '\'' +
                ", numberOfGuests='" + numberOfGuests + '\'' +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                '}';
    }
}
