package com.example.demo54.Rayat.User4;

public class Room {

    private String roomType;
    private int NumberOfRooms;
    private boolean isAvailable;

    public Room(String roomType, boolean isAvailable, int numberOfRooms) {
        this.roomType = roomType;
        this.isAvailable = isAvailable;
        this.NumberOfRooms = numberOfRooms;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfRooms() {
        return NumberOfRooms;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
