package com.example.demo54.Rayat.User4;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class Available_Room_Count_Controller
{
    @javafx.fxml.FXML
    private Label availableRoomCountLabel;

    @javafx.fxml.FXML
    public void initialize() {

        int count = 0;
        for (Hotel hotel : Hotel_Data.hotelList) {
            if (hotel.isAvailable()) {
                count = count + hotel.getNumberOfRooms();
            }
        }
        availableRoomCountLabel.setText(String.valueOf(count));
    }


    @javafx.fxml.FXML
    public void availableRoomCountRefreshButtonOA(ActionEvent actionEvent) {

        int count = 0;
        for (Hotel hotel : Hotel_Data.hotelList) {
            if (hotel.isAvailable()) {
                count = count + hotel.getNumberOfRooms();
            }
        }
        availableRoomCountLabel.setText(String.valueOf(count));
    }
}