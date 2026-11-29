package com.example.demo54.Rayat.User4;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class View_Hotel_Listings_Controller
{
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> hotelNameTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> contactNumberTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> cityNameTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> hotelCatagoryTC;
    @javafx.fxml.FXML
    private TableView<Hotel> viewListingsTV;
    @javafx.fxml.FXML
    private TableColumn<Hotel, Boolean> isListingAvailableTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> roomTypeTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, Integer> numberOfRoomsTC;

    @javafx.fxml.FXML
    public void initialize() {

        hotelNameTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        hotelCatagoryTC.setCellValueFactory(new PropertyValueFactory<>("hotelCategory"));
        cityNameTC.setCellValueFactory(new PropertyValueFactory<>("cityName"));
        contactNumberTC.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        isListingAvailableTC.setCellValueFactory(new PropertyValueFactory<>("available"));
        roomTypeTC.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        numberOfRoomsTC.setCellValueFactory(new PropertyValueFactory<>("numberOfRooms"));

        viewListingsTV.setItems(FXCollections.observableArrayList(Hotel_Data.hotelList));

    }
}