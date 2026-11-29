package com.example.demo54.Rayat.User4;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class View_Hotel_Catagory_Controller
{
    @javafx.fxml.FXML
    private TableView<Hotel> hotelRatingTV;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> hotelRatingNameTC;
    @javafx.fxml.FXML
    private TableColumn<Hotel, String> catagoryHotelTC;

    @javafx.fxml.FXML
    public void initialize() {

        hotelRatingNameTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        catagoryHotelTC.setCellValueFactory(new PropertyValueFactory<>("hotelCategory"));

        hotelRatingTV.setItems(FXCollections.observableArrayList(Hotel_Data.hotelList));
    }
}