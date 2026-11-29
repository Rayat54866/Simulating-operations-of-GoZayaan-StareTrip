package com.example.demo54.Rayat.User4;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class View_Hotel_Locations_Controller
{
    @javafx.fxml.FXML
    private TableView<Hotel> hotelLocationTV;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> locationHotelTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> hotelLocationCityTC;

    @javafx.fxml.FXML
    public void initialize() {

        locationHotelTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        hotelLocationCityTC.setCellValueFactory(new PropertyValueFactory<>("cityName"));
        hotelLocationTV.setItems(FXCollections.observableArrayList(Hotel_Data.hotelList));
    }
}