package com.example;

import java.io.Serializable;

public class FinanceOfficer extends User implements Serializable {
    private String officerID;
    private String branchLocation;

    public FinanceOfficer(String userID, String name, String email, String password, String officerID, String branchLocation) {
        super(userID, name, email, password);
        this.officerID = officerID;
        this.branchLocation = branchLocation;
    }

    public String getOfficerID() {
        return officerID;
    }

    public void setOfficerID(String officerID) {
        this.officerID = officerID;
    }

    public String getBranchLocation() {
        return branchLocation;
    }

    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }
}

