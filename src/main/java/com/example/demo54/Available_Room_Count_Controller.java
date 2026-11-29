package com.example.demo54;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class Available_Room_Count_Controller
{
    @javafx.fxml.FXML
    private Label availableRoomCountLabel;

    @javafx.fxml.FXML
    public void initialize() {
        int count = 0;
        for (Room room : Room_Data.roomList) {
            if (room.isAvailable()) {
                count = count + room.getNumberOfRooms();
            }
        }
        availableRoomCountLabel.setText(String.valueOf(count));
    }


    @javafx.fxml.FXML
    public void availableRoomCountRefreshButtonOA(ActionEvent actionEvent) {
        int count = 0;
        for (Room room : Room_Data.roomList) {
            if (room.isAvailable()) {
                count = count + room.getNumberOfRooms();
            }
        }
        availableRoomCountLabel.setText(String.valueOf(count));
    }
}