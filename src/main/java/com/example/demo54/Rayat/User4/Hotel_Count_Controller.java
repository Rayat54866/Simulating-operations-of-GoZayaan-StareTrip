package com.example.demo54.Rayat.User4;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class Hotel_Count_Controller
{
    @javafx.fxml.FXML
    private Label hotelCountLabel;

    @javafx.fxml.FXML
    public void initialize() {

        hotelCountLabel.setText(String.valueOf(Hotel_Data.hotelList.size()));

    }

    @javafx.fxml.FXML
    public void hotelCountRefreshButtonOA(ActionEvent actionEvent) {

        hotelCountLabel.setText(String.valueOf(Hotel_Data.hotelList.size()));

    }
}