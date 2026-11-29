package com.example.demo54;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class View_Room_Types_Controller
{
    @javafx.fxml.FXML
    private TableColumn<Room, String> AvailableRoomTypesTC;
    @javafx.fxml.FXML
    private TableColumn<Room, Integer> numberOfRoomTC;
    @javafx.fxml.FXML
    private TableView<Room> AvailableRoomTypesTV;

    @javafx.fxml.FXML
    public void initialize() {

        AvailableRoomTypesTC.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        numberOfRoomTC.setCellValueFactory(new PropertyValueFactory<>("numberOfRooms"));

        ArrayList<Room> availableRooms = new ArrayList<>();

        for (Room room : Room_Data.roomList) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        AvailableRoomTypesTV.setItems(FXCollections.observableArrayList(availableRooms));
    }
}