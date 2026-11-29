package com.example.demo54;

public class UpdateSeatCapacityAndFlightFare {
    private String flightNumber;
    private String route;
    private int seatCapacity;
    private int availableSeat;
    private int fare;

    public UpdateSeatCapacityAndFlightFare(String flightNumber, String route, int seatCapacity, int availableSeat, int fare) {
        this.flightNumber = flightNumber;
        this.route = route;
        this.seatCapacity = seatCapacity;
        this.availableSeat = availableSeat;
        this.fare = fare;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getRoute() {
        return route;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public int getAvailableSeat() {
        return availableSeat;
    }

    public int getFare() {
        return fare;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public void setAvailableSeat(int availableSeat) {
        this.availableSeat = availableSeat;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "UpdateSeatCapacityAndFlightFare{" +
                "flightNumber='" + flightNumber + '\'' +
                ", route='" + route + '\'' +
                ", seatCapacity=" + seatCapacity +
                ", availableSeat=" + availableSeat +
                ", fare=" + fare +
                '}';
    }
}
