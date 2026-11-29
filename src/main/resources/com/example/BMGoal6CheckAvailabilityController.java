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

public class BMGoal6CheckAvailabilityController {
    @FXML private TextField destSearchField;
    @FXML private TableView<TourPackage> tableView;
    @FXML private TableColumn<TourPackage, String> colId, colName, colDest;
    @FXML private TableColumn<TourPackage, Double> colPrice;
    @FXML private TableColumn<TourPackage, Integer> colSlots;
    private ArrayList<TourPackage> list = new ArrayList<>();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<TourPackage, String>("packageID"));
        colName.setCellValueFactory(new PropertyValueFactory<TourPackage, String>("packageName"));
        colDest.setCellValueFactory(new PropertyValueFactory<TourPackage, String>("destination"));
        colPrice.setCellValueFactory(new PropertyValueFactory<TourPackage, Double>("price"));
        colSlots.setCellValueFactory(new PropertyValueFactory<TourPackage, Integer>("availableSlots"));

        File f = new File("packages.bin");
        if (!f.exists()) return;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                list.add((TourPackage) ois.readObject());
            }
        } catch (EOFException e) {
            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void checkOnAction(ActionEvent event) {
        String dest = destSearchField.getText();
        ArrayList<TourPackage> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            TourPackage tp = list.get(i);
            if (tp.getAvailableSlots() > 0 && (dest.isEmpty() || tp.getDestination().equalsIgnoreCase(dest))) {
                result.add(tp);
            }
        }
        tableView.getItems().setAll(result);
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
