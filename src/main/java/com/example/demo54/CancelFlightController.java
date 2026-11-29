package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class CancelFlightController
{
    @javafx.fxml.FXML
    private TableColumn<CancelFlight,String> flightStatusTC;
    @javafx.fxml.FXML
    private TableColumn<CancelFlight,String> flightNumTC;
    @javafx.fxml.FXML
    private TableColumn<CancelFlight,String> depTimeTC;
    @javafx.fxml.FXML
    private TableView<CancelFlight>cancelFlightTV;
    @javafx.fxml.FXML
    private TableColumn<CancelFlight, LocalDate> depDateTC;
    @javafx.fxml.FXML
    private TableColumn<CancelFlight,String> routeTC;
    ArrayList<CancelFlight> cf = new ArrayList<>();


    @javafx.fxml.FXML
    public void initialize() {
        flightNumTC.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        routeTC.setCellValueFactory(new PropertyValueFactory<>("route"));
        depDateTC.setCellValueFactory(new PropertyValueFactory<>("departureDate"));
        depTimeTC.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        flightStatusTC.setCellValueFactory(new PropertyValueFactory<>("flightStatus"));


    }


    @javafx.fxml.FXML
    public void handleBackButton() {
    }

    @javafx.fxml.FXML
    public void cancelFlightButton() {
    }
}