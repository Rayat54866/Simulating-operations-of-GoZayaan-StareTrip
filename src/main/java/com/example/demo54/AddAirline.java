package com.example.demo54;

public class AddAirline {
    private String airlineName;
    private String airlineCode;
    private int contactNumber;
    private String email;

    public AddAirline(String airlineName, String airlineCode, int contactNumber, String email) {
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public int getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setContactNumber(int contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "AddAirline{" +
                "airlineName='" + airlineName + '\'' +
                ", airlineCode='" + airlineCode + '\'' +
                ", contactNumber=" + contactNumber +
                ", email='" + email + '\'' +
                '}';
    }
}
