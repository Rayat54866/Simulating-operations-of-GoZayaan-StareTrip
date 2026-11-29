package com.example.demo54;

public class Payment {
    private boolean bKash,Nagad,Card;
    private String phoneOrCardNum;
    private int pinOrPass;

    public Payment(boolean bKash, boolean nagad, boolean card, String phoneOrCardNum, int pinOrPass) {
        this.bKash = bKash;
        Nagad = nagad;
        Card = card;
        this.phoneOrCardNum = phoneOrCardNum;
        this.pinOrPass = pinOrPass;
    }

    public void setPinOrPass(int pinOrPass) {
        this.pinOrPass = pinOrPass;
    }

    public void setbKash(boolean bKash) {
        this.bKash = bKash;
    }

    public void setNagad(boolean nagad) {
        Nagad = nagad;
    }

    public void setCard(boolean card) {
        Card = card;
    }

    public boolean isbKash() {
        return bKash;
    }

    public boolean isNagad() {
        return Nagad;
    }

    public boolean isCard() {
        return Card;
    }

    public String getPhoneOrCardNum() {
        return phoneOrCardNum;
    }

    public int getPinOrPass() {
        return pinOrPass;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "bKash=" + bKash +
                ", Nagad=" + Nagad +
                ", Card=" + Card +
                ", phoneOrCardNum='" + phoneOrCardNum + '\'' +
                ", pinOrPass=" + pinOrPass +
                '}';
    }
}
