package com.example.demo54;

import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SearchFlightController
{
    @javafx.fxml.FXML
    private TextField NoOfPassengerTextField;
    @javafx.fxml.FXML
    private DatePicker ReturnDateDatePicker;
    @javafx.fxml.FXML
    private Label invalidInputLabel;
    @javafx.fxml.FXML
    private TextField departureCityTextField;
    @javafx.fxml.FXML
    private TextField DestinationTextField;
    @javafx.fxml.FXML
    private DatePicker departureDateDatePicker;
    @javafx.fxml.FXML
    private Label noFligtsMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleSearchFlightsButton() {
    }
}