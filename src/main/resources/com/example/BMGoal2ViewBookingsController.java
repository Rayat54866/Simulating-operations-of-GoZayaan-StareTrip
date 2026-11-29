package com.example.simulationofgozayaan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;

public class BMGoal2ViewBookingsController {
    @FXML private TextField searchField;
    @FXML private TableView<Booking> tableView;
    @FXML private TableColumn<Booking, String> colId, colCust, colPkg, colDate, colStatus;
    @FXML private TableColumn<Booking, Double> colAmount;
    private ArrayList<Booking> list = new ArrayList<>();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<Booking, String>("bookingID"));
        colCust.setCellValueFactory(new PropertyValueFactory<Booking, String>("customerID"));
        colPkg.setCellValueFactory(new PropertyValueFactory<Booking, String>("packageID"));
        colDate.setCellValueFactory(new PropertyValueFactory<Booking, String>("travelDate"));
        colAmount.setCellValueFactory(new PropertyValueFactory<Booking, Double>("totalAmount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<Booking, String>("status"));
        loadData();
    }

    private void loadData() {
        list.clear();
        File f = new File("bookings.bin");
        if (!f.exists()) return;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                list.add((Booking) ois.readObject());
            }
        } catch (EOFException e) {
            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void searchOnAction(ActionEvent event) {
        ArrayList<Booking> filtered = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getBookingID().equalsIgnoreCase(searchField.getText())) {
                filtered.add(list.get(i));
            }
        }
        tableView.getItems().setAll(filtered);
    }

    @FXML
    public void showAllOnAction(ActionEvent event) {
        tableView.getItems().setAll(list);
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/BookingManagerDashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
