package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ViewBookingsConfirmationController
{
    @javafx.fxml.FXML
    private TableColumn<ViewBookingConfirmation,LocalDate> bookingDateTC;
    @javafx.fxml.FXML
    private TableColumn<ViewBookingConfirmation,String>  typeTC;
    @javafx.fxml.FXML
    private TableColumn<ViewBookingConfirmation,String> refTC;
    @javafx.fxml.FXML
    private TableColumn<ViewBookingConfirmation,LocalDate> travelStayDateTC;
    @javafx.fxml.FXML
    private TableColumn<ViewBookingConfirmation,String>  bookingStatusTC;
    @javafx.fxml.FXML
    private TableView<ViewBookingConfirmation> bookingHistoryTV;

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

    @javafx.fxml.FXML
    public void handleViewConfirmationButton() {
    }
}