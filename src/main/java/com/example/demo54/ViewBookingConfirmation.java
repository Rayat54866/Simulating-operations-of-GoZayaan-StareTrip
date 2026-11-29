package com.example.demo54;

import java.time.LocalDate;

public class ViewBookingConfirmation {
    private String bookingReference;
    private String bookingType;
    private LocalDate travelOrStayDate;
    private LocalDate bookingDate;
    private String bookingStatus;
    private String passengerOrGuestDetails;
    private String paymentStatus;

    public ViewBookingConfirmation(String bookingReference, String bookingType, LocalDate travelOrStayDate, LocalDate bookingDate, String bookingStatus, String passengerOrGuestDetails, String paymentStatus) {
        this.bookingReference = bookingReference;
        this.bookingType = bookingType;
        this.travelOrStayDate = travelOrStayDate;
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
        this.passengerOrGuestDetails = passengerOrGuestDetails;
        this.paymentStatus = paymentStatus;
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

    public String getPassengerOrGuestDetails() {
        return passengerOrGuestDetails;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public String toString() {
        return "ViewBookingConfirmation{" +
                "bookingReference='" + bookingReference + '\'' +
                ", bookingType='" + bookingType + '\'' +
                ", travelOrStayDate=" + travelOrStayDate +
                ", bookingDate=" + bookingDate +
                ", bookingStatus='" + bookingStatus + '\'' +
                ", passengerOrGuestDetails='" + passengerOrGuestDetails + '\'' +
                ", paymentStatus='" + paymentStatus + '\'' +
                '}';
    }
}
