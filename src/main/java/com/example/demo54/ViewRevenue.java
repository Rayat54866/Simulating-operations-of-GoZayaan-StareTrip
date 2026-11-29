package com.example.demo54;

public class ViewRevenue {
    private String flightNumber;
    private String startDate;
    private String endDate;
    private int confirmedBookings;
    private int totalRevenue;

    public ViewRevenue(String flightNumber, String startDate, String endDate, int confirmedBookings, int totalRevenue) {
        this.flightNumber = flightNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.confirmedBookings = confirmedBookings;
        this.totalRevenue = totalRevenue;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public int getConfirmedBookings() {
        return confirmedBookings;
    }

    public int getTotalRevenue() {
        return totalRevenue;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "ViewRevenue{" +
                "flightNumber='" + flightNumber + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", confirmedBookings=" + confirmedBookings +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
