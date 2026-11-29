package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ViewUpcomingFlightBookingController
{
    @javafx.fxml.FXML
    private TableColumn<ViewUpcomingFlightBooking, LocalDate>departureDateTC;
    @javafx.fxml.FXML
    private TableColumn<ViewUpcomingFlightBooking,String> flightNumTC;
    @javafx.fxml.FXML
    private TableColumn<ViewUpcomingFlightBooking,Integer> bookedSeatsTC;
    @javafx.fxml.FXML
    private TableColumn<ViewUpcomingFlightBooking,String> bookingStatusTC;
    @javafx.fxml.FXML
    private TableView<ViewUpcomingFlightBooking> ViewUpcomingFlightBookingTV;
    @javafx.fxml.FXML
    private TableColumn routeTC;

    @javafx.fxml.FXML
    public void initialize() {
        flightNumTC.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        routeTC.setCellValueFactory(new PropertyValueFactory<>("route"));
        departureDateTC.setCellValueFactory(new PropertyValueFactory<>("departureDate"));
        bookedSeatsTC.setCellValueFactory(new PropertyValueFactory<>("bookedSeats"));
        bookingStatusTC.setCellValueFactory(new PropertyValueFactory<>("bookingStatus"));

    }

    @javafx.fxml.FXML
    public void handleBackButton() {
    }

    @javafx.fxml.FXML
    public void handleViewDetailsButton() {
    }
}