package com.example.project.maisha;

import java.io.Serializable;

public class Client implements Serializable {
    private static final long serialVersionUID = 1L;
    private String ClientID;
    private String name;
    private String email;
    private String phone;
    private String Gender;
    private String address;

    public Client(String address, String agentID, String email, String gender, String name, String phone) {
        this.address = address;
        this.ClientID = agentID;
        this.email = email;
        Gender = gender;
        this.name = name;
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAgentID() {
        return ClientID;
    }

    public void setAgentID(String agentID) {
        this.ClientID = agentID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return  address + "," +  ClientID +"," + name + "," + email + "," + phone + "," +  Gender + "\n" ;

    }



}
