package com.example.demo54.Rayat.User4;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class Available_Hotels_Listing_Controller
{
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> AvailableHotelContactNumberTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> AvailableCityNameTC;
    @javafx.fxml.FXML
    private TableView<Hotel> AvailableHotelListingsTV;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> AvailableHotelNameTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> AvailableHotelCatagoryTC;

    @javafx.fxml.FXML
    public void initialize() {
        AvailableHotelNameTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        AvailableHotelCatagoryTC.setCellValueFactory(new PropertyValueFactory<>("hotelCategory"));
        AvailableCityNameTC.setCellValueFactory(new PropertyValueFactory<>("cityName"));
        AvailableHotelContactNumberTC.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));

        ArrayList<Hotel> availableHotels = new ArrayList<>();

        for (Hotel hotel : Hotel_Data.hotelList) {
            if (hotel.isAvailable()) {
                availableHotels.add(hotel);
            }
        }
        AvailableHotelListingsTV.setItems(FXCollections.observableArrayList(availableHotels));
    }
}