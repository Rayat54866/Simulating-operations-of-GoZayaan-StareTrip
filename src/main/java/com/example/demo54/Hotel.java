package com.example.demo54;

public class Hotel {

    private String hotelName, hotelCategory, cityName, contactNumber;
    private boolean isAvailable;

    public Hotel(String hotelName, String hotelCategory, String cityName, String contactNumber, boolean isAvailable) {
        this.hotelName = hotelName;
        this.hotelCategory = hotelCategory;
        this.cityName = cityName;
        this.contactNumber = contactNumber;
        this.isAvailable = isAvailable;
    }

    public String getHotelName() {
        return hotelName;
    }

    public String getHotelCategory() {
        return hotelCategory;
    }

    public String getCityName() {
        return cityName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }



}
