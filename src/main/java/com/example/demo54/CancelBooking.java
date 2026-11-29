package com.example.demo54;

import java.time.LocalDate;

public class CancelBooking {
    private String bookingReference;
    private String bookingType;
    private LocalDate travelOrStayDate;
    private LocalDate bookingDate;
    private String bookingStatus;

    public CancelBooking(String bookingReference, String bookingType, LocalDate travelOrStayDate, LocalDate bookingDate, String bookingStatus) {
        this.bookingReference = bookingReference;
        this.bookingType = bookingType;
        this.travelOrStayDate = travelOrStayDate;
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public String getBookingType() {
        return bookingType;
    }

    public LocalDate getTravelOrStayDate() {
        return travelOrStayDate;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "CancelBooking{" +
                "bookingReference='" + bookingReference + '\'' +
                ", bookingType='" + bookingType + '\'' +
                ", travelOrStayDate=" + travelOrStayDate +
                ", bookingDate=" + bookingDate +
                ", bookingStatus='" + bookingStatus + '\'' +
                '}';
    }
}
