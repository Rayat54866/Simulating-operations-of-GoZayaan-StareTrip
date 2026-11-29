package com.example.demo54;

public class AddFlightRoute {
    private String departureCity;
    private String destinationCity;
    private String estFlightDuration;
    private int distance;

    public AddFlightRoute(String departureCity, String destinationCity, String estFlightDuration, int distance) {
        this.departureCity = departureCity;
        this.destinationCity = destinationCity;
        this.estFlightDuration = estFlightDuration;
        this.distance = distance;
    }

    public String getDepartureCity() {
        return departureCity;
    }

    public String getEstFlightDuration() {
        return estFlightDuration;
    }

    public String getDestinationCity() {
        return destinationCity;
    }

    public int getDistance() {
        return distance;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    public void setDestinationCity(String destinationCity) {
        this.destinationCity = destinationCity;
    }

    @Override
    public String toString() {
        return "AddFlightRoute{" +
                "departureCity='" + departureCity + '\'' +
                ", destinationCity='" + destinationCity + '\'' +
                ", estFlightDuration='" + estFlightDuration + '\'' +
                ", distance=" + distance +
                '}';
    }
}
