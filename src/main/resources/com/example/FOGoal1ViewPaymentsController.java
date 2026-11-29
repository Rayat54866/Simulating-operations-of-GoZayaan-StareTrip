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

public class FOGoal1ViewPaymentsController {
    @FXML private TextField searchField;
    @FXML private TableView<Payment> tableView;
    @FXML private TableColumn<Payment, String> colPayId, colBkId, colMethod, colStatus, colDate;
    @FXML private TableColumn<Payment, Double> colAmount;
    private ArrayList<Payment> list = new ArrayList<>();

    @FXML
    public void initialize() {
        colPayId.setCellValueFactory(new PropertyValueFactory<Payment, String>("paymentID"));
        colBkId.setCellValueFactory(new PropertyValueFactory<Payment, String>("bookingID"));
        colAmount.setCellValueFactory(new PropertyValueFactory<Payment, Double>("amount"));
        colMethod.setCellValueFactory(new PropertyValueFactory<Payment, String>("paymentMethod"));
        colStatus.setCellValueFactory(new PropertyValueFactory<Payment, String>("status"));
        colDate.setCellValueFactory(new PropertyValueFactory<Payment, String>("paymentDate"));

        File f = new File("payments.bin");
        if (!f.exists()) return;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) { list.add((Payment) ois.readObject()); }
        } catch (EOFException e) { tableView.getItems().setAll(list); } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void searchOnAction(ActionEvent event) {
        ArrayList<Payment> filtered = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getBookingID().equalsIgnoreCase(searchField.getText())) { filtered.add(list.get(i)); }
        }
        tableView.getItems().setAll(filtered);
    }

    @FXML public void showAllOnAction(ActionEvent event) { tableView.getItems().setAll(list); }

    @FXML
    public void backOnAction(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("FinanceOfficerDashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
