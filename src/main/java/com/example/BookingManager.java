package com.example;

import java.io.Serializable;

public class BookingManager extends User implements Serializable {
    private String managerID;
    private String branchLocation;

    public BookingManager(String userID, String name, String email, String password, String managerID, String branchLocation) {
        super(userID, name, email, password);
        this.managerID = managerID;
        this.branchLocation = branchLocation;
    }

    public String getManagerID() {
        return managerID;
    }

    public void setManagerID(String managerID) {
        this.managerID = managerID;
    }

    public String getBranchLocation() {
        return branchLocation;
    }

    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }
}

