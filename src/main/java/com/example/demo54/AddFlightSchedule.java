package com.example.demo54;

import java.time.LocalDate;

public class AddFlightSchedule {
    private String flightNo;
    private String departureCity;
    private String destination;
    private int seatCapacity;
    private LocalDate departureDate;
    private String departureTime;
    private String arrivalTime;
    private int fare;

    public AddFlightSchedule(String flightNo, String departureCity, String destination, int seatCapacity, LocalDate departureDate, String departureTime, String arrivalTime, int fare) {
        this.flightNo = flightNo;
        this.departureCity = departureCity;
        this.destination = destination;
        this.seatCapacity = seatCapacity;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.fare = fare;
    }

    public String getFlightNo() {
        return flightNo;
    }

    public String getDepartureCity() {
        return departureCity;
    }

    public String getDestination() {
        return destination;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getFare() {
        return fare;
    }

    public void setFlightNo(String flightNo) {
        this.flightNo = flightNo;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "AddFlightSchedule{" +
                "flightNo='" + flightNo + '\'' +
                ", departureCity='" + departureCity + '\'' +
                ", destination='" + destination + '\'' +
                ", seatCapacity=" + seatCapacity +
                ", departureDate=" + departureDate +
                ", departureTime='" + departureTime + '\'' +
                ", arrivalTime='" + arrivalTime + '\'' +
                ", fare=" + fare +
                '}';
    }
}
