package com.example.demo54;

public class BookHotel {
    private String hotelName;
    private String roomType;
    private int numberOfRooms;
    private String priceByRoomType;
    private String guestName;
    private int age;
    private int contactNumber;
    private String gender;
    private int daysOfStay;

    public BookHotel(String selectHotel, String roomType, int numberOfRooms, String priceByRoomType, String guestName, int age, int contactNumber, String gender, int daysOfStay) {
        this.hotelName = selectHotel;
        this.roomType = roomType;
        this.numberOfRooms = numberOfRooms;
        this.priceByRoomType = priceByRoomType;
        this.guestName = guestName;
        this.age = age;
        this.contactNumber = contactNumber;
        this.gender = gender;
        this.daysOfStay = daysOfStay;
    }

    public String getSelectHotel() {
        return hotelName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public String getPriceByRoomType() {
        return priceByRoomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getAge() {
        return age;
    }

    public int getContactNumber() {
        return contactNumber;
    }

    public String getGender() {
        return gender;
    }

    public int getDaysOfStay() {
        return daysOfStay;
    }

    public void setSelectHotel(String selectHotel) {
        this.hotelName = selectHotel;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public void setDaysOfStay(int daysOfStay) {
        this.daysOfStay = daysOfStay;
    }

    @Override
    public String toString() {
        return "BookHotel{" +
                "selectHotel='" + hotelName + '\'' +
                ", roomType='" + roomType + '\'' +
                ", numberOfRooms=" + numberOfRooms +
                ", priceByRoomType=" + priceByRoomType +
                ", guestName='" + guestName + '\'' +
                ", age=" + age +
                ", contactNumber=" + contactNumber +
                ", gender='" + gender + '\'' +
                ", daysOfStay=" + daysOfStay +
                '}';
    }
}
