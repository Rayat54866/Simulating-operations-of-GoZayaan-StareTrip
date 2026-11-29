package com.example.demo54.Rayat.User4;

public class Hotel {

    private String hotelName, hotelCategory, cityName, contactNumber, roomType;
    private int numberOfRooms;
    private boolean isAvailable;

    public Hotel(String hotelName, String hotelCategory, String cityName, String contactNumber, String roomType, int numberOfRooms, boolean isAvailable) {
        this.hotelName = hotelName;
        this.hotelCategory = hotelCategory;
        this.cityName = cityName;
        this.contactNumber = contactNumber;
        this.roomType = roomType;
        this.numberOfRooms = numberOfRooms;
        this.isAvailable = isAvailable;
    }

    public String getHotelName() {
        return hotelName;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getCityName() {
        return cityName;
    }

    public String getHotelCategory() {
        return hotelCategory;
    }
}
