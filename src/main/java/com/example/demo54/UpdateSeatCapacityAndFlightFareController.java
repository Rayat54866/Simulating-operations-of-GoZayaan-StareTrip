package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class UpdateSeatCapacityAndFlightFareController
{
    @javafx.fxml.FXML
    private TextField updatedFareTF;
    @javafx.fxml.FXML
    private TableView<UpdateSeatCapacityAndFlightFare> updateSeatCapAndFlightFareTV;
    @javafx.fxml.FXML
    private TableColumn<UpdateSeatCapacityAndFlightFare,Integer> availableSeatsTC;
    @javafx.fxml.FXML
    private TableColumn<UpdateSeatCapacityAndFlightFare,Integer> seatCapacityTC;
    @javafx.fxml.FXML
    private TextField updatedAvailableSeatTF;
    @javafx.fxml.FXML
    private TableColumn<UpdateSeatCapacityAndFlightFare,Integer> fareTC;
    @javafx.fxml.FXML
    private TableColumn<UpdateSeatCapacityAndFlightFare,String> flightNoTC;
    @javafx.fxml.FXML
    private TableColumn<UpdateSeatCapacityAndFlightFare,String> routeTC;

    @javafx.fxml.FXML
    public void initialize() {
        flightNoTC.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        routeTC.setCellValueFactory(new PropertyValueFactory<>("route"));
        seatCapacityTC.setCellValueFactory(new PropertyValueFactory<>("seatCapacity"));
        availableSeatsTC.setCellValueFactory(new PropertyValueFactory<>("availableSeat"));
        fareTC.setCellValueFactory(new PropertyValueFactory<>("fare"));
    }

    @javafx.fxml.FXML
    public void handleUpdateFlightButton() {
    }
}