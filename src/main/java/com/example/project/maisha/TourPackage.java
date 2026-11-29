package com.example.project.maisha;

public class TourPackage {

    private String packageId;
    private String packagename;
    private String destination;
    private String duration;
    private double price;
    private String Availability;


    public TourPackage(String packageId, String packagename,
                       String destination, String duration) {

        this.packageId = packageId;
        this.packagename = packagename;
        this.destination = destination;
        this.duration = duration;
        this.Availability = "Available";
    }

    public TourPackage(String availability, String destination, String duration,
                       String packageId, String packagename, double price) {

        this.Availability = availability;
        this.destination = destination;
        this.duration = duration;
        this.packageId = packageId;
        this.packagename = packagename;
        this.price = price;
    }

    public TourPackage(String name, String destination, String duration) {
        this.packagename = name;
        this.destination = destination;
        this.duration = duration;
    }

    public String getAvailability() {
        return Availability;
    }

    public void setAvailability(String availability) {
        Availability = availability;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public String getPackagename() {
        return packagename;
    }

    public void setPackagename(String packagename) {
        this.packagename = packagename;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "TourPackage{" +
                "Availability='" + Availability + '\'' +
                ", packageId='" + packageId + '\'' +
                ", packagename='" + packagename + '\'' +
                ", destination='" + destination + '\'' +
                ", duration='" + duration + '\'' +
                ", price=" + price +
                '}';
    }
}
