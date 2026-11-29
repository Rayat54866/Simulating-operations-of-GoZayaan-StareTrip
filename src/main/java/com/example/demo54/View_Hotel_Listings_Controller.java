package com.example.demo54;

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
    public void initialize() {

        hotelNameTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        hotelCatagoryTC.setCellValueFactory(new PropertyValueFactory<>("hotelCategory"));
        cityNameTC.setCellValueFactory(new PropertyValueFactory<>("cityName"));
        contactNumberTC.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        isListingAvailableTC.setCellValueFactory(new PropertyValueFactory<>("isAvailable"));
        viewListingsTV.setItems(FXCollections.observableArrayList(Hotel_Data.hotelList));

    }
}