package com.example.demo54;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewRevenueController
{
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private TableView<ViewRevenue> viewRevenueTV;
    @javafx.fxml.FXML
    private TableColumn<ViewRevenue,Integer> noOfConfirmedBookingTC;
    @javafx.fxml.FXML
    private TableColumn<ViewRevenue,Integer> totalRevenueTC;
    @javafx.fxml.FXML
    private TextField flightNoTF;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TableColumn<ViewRevenue,String> flightNoTC;

    @javafx.fxml.FXML
    public void initialize() {
        flightNoTC.setCellValueFactory(new PropertyValueFactory<>("flightNumber"));
        noOfConfirmedBookingTC.setCellValueFactory(new PropertyValueFactory<>("confirmedBookings"));
        totalRevenueTC.setCellValueFactory(new PropertyValueFactory<>("totalRevenue"));

    }

    @javafx.fxml.FXML
    public void handleViewRevenueButton() {
    }
}