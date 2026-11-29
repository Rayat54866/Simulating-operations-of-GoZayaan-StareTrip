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

public class BMGoal5ManagePackagesController {
    @FXML private TextField idField, nameField, destField, priceField, slotsField;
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
        loadData();
    }

    private void loadData() {
        list.clear();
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
    public void savePackageOnAction(ActionEvent event) {
        if (idField.getText().isEmpty() || priceField.getText().isEmpty() || slotsField.getText().isEmpty()) return;
        String id = idField.getText();
        boolean updated = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPackageID().equalsIgnoreCase(id)) {
                list.get(i).setPackageName(nameField.getText());
                list.get(i).setDestination(destField.getText());
                list.get(i).setPrice(Double.parseDouble(priceField.getText()));
                list.get(i).setAvailableSlots(Integer.parseInt(slotsField.getText()));
                updated = true;
            }
        }
        if (!updated) {
            list.add(new TourPackage(id, nameField.getText(), destField.getText(), Double.parseDouble(priceField.getText()), Integer.parseInt(slotsField.getText())));
        }
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("packages.bin"));
            for (int i = 0; i < list.size(); i++) {
                oos.writeObject(list.get(i));
            }
            oos.close();
            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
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
