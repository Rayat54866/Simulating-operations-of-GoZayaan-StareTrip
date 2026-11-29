package com.example;

import java.io.Serializable;

public class Invoice implements Serializable {
    private String invoiceID;
    private String bookingID;
    private double taxAmount;
    private double netPayable;

    public Invoice(String invoiceID, String bookingID, double taxAmount, double netPayable) {
        this.invoiceID = invoiceID;
        this.bookingID = bookingID;
        this.taxAmount = taxAmount;
        this.netPayable = netPayable;
    }

    public String getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        this.invoiceID = invoiceID;
    }

    public String getBookingID() {
        return bookingID;
    }

    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public double getNetPayable() {
        return netPayable;
    }

    public void setNetPayable(double netPayable) {
        this.netPayable = netPayable;
    }
}

