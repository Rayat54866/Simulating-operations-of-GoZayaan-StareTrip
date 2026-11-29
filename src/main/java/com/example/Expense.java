package com.example;

import java.io.Serializable;

public class Expense implements Serializable {
    private String expenseID;
    private String category;
    private double amount;
    private String expenseDate;

    public Expense(String expenseID, String category, double amount, String expenseDate) {
        this.expenseID = expenseID;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
    }

    public String getExpenseID() {
        return expenseID;
    }

    public void setExpenseID(String expenseID) {
        this.expenseID = expenseID;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(String expenseDate) {
        this.expenseDate = expenseDate;
    }
}
