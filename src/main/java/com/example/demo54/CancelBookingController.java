package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class CancelBookingController
{
    @javafx.fxml.FXML
    private TableColumn<CancelBooking, LocalDate>bookingDateTC;
    @javafx.fxml.FXML
    private TableColumn<CancelBooking,String> typeTC;
    @javafx.fxml.FXML
    private TableColumn<CancelBooking,Integer> refTC;
    @javafx.fxml.FXML
    private TableColumn<CancelBooking,LocalDate> travelStayDateTC;
    @javafx.fxml.FXML
    private TableColumn<CancelBooking,String> bookingStatusTC;
    @javafx.fxml.FXML
    private TableView<CancelBooking> bookingHistoryTV;
    ArrayList<CancelBooking> Cb = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        refTC.setCellValueFactory(new PropertyValueFactory<>("bookingReference"));
        typeTC.setCellValueFactory(new PropertyValueFactory<>("bookingType"));
        travelStayDateTC.setCellValueFactory(new PropertyValueFactory<>("travelOrStayDate"));
        bookingDateTC.setCellValueFactory(new PropertyValueFactory<>("bookingDate"));
        bookingStatusTC.setCellValueFactory(new PropertyValueFactory<>("bookingStatus"));



    }

    @javafx.fxml.FXML
    public void handleCancelBookingButton() {

    }
}