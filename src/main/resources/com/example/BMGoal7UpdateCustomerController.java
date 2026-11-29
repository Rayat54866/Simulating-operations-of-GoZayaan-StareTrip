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

public class BMGoal7UpdateCustomerController {
    @FXML private TextField idField, nameField, phoneField, nidField;
    @FXML private TableView<CustomerProfile> tableView;
    @FXML private TableColumn<CustomerProfile, String> colId, colName, colPhone, colNid;
    private ArrayList<CustomerProfile> list = new ArrayList<>();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<CustomerProfile, String>("customerID"));
        colName.setCellValueFactory(new PropertyValueFactory<CustomerProfile, String>("fullName"));
        colPhone.setCellValueFactory(new PropertyValueFactory<CustomerProfile, String>("phoneNumber"));
        colNid.setCellValueFactory(new PropertyValueFactory<CustomerProfile, String>("passportOrNID"));

        File f = new File("customers.bin");
        if (!f.exists()) return;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                list.add((CustomerProfile) ois.readObject());
            }
        } catch (EOFException e) {
            tableView.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void saveCustomerOnAction(ActionEvent event) {
        if (idField.getText().isEmpty() || nameField.getText().isEmpty()) return;
        String cid = idField.getText();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCustomerID().equalsIgnoreCase(cid)) {
                list.get(i).setFullName(nameField.getText());
                list.get(i).setPhoneNumber(phoneField.getText());
                list.get(i).setPassportOrNID(nidField.getText());
                found = true;
            }
        }
        if (!found) {
            list.add(new CustomerProfile(cid, nameField.getText(), phoneField.getText(), nidField.getText()));
        }
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("customers.bin"));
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
