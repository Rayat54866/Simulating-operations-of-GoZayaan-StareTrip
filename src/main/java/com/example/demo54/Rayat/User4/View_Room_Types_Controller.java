package com.example.demo54.Rayat.User4;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class View_Room_Types_Controller
{
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> AvailableRoomTypesTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, Integer> numberOfRoomTC;
    @javafx.fxml.FXML
    private TableView<Hotel> AvailableRoomTypesTV;

    @javafx.fxml.FXML
    public void initialize() {

        AvailableRoomTypesTC.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        numberOfRoomTC.setCellValueFactory(new PropertyValueFactory<>("numberOfRooms"));
        ArrayList<Hotel> availableRooms = new ArrayList<>();

        for (Hotel hotel : Hotel_Data.hotelList) {
            if (hotel.isAvailable()) {
                availableRooms.add(hotel);
            }
        }
        AvailableRoomTypesTV.setItems(FXCollections.observableArrayList(availableRooms));
    }
}