package com.example.simulationofgozayaan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;

public class BMGoal1RegisterBookingController {
    @FXML private TextField bkIdField, custIdField, pkgIdField, amountField;
    @FXML private DatePicker datePicker;
    @FXML private Label statusLabel;

    @FXML
    public void confirmBookingOnAction(ActionEvent event) {
        if (bkIdField.getText().isEmpty() || datePicker.getValue() == null || amountField.getText().isEmpty()) {
            statusLabel.setText("Error: Fill all fields!");
            return;
        }
        ArrayList<Booking> list = new ArrayList<>();
        File f = new File("bookings.bin");
        if (f.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                while (true) {
                    list.add((Booking) ois.readObject());
                }
            } catch (EOFException e) {
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Booking b = new Booking(bkIdField.getText(), custIdField.getText(), pkgIdField.getText(), datePicker.getValue().toString(), Double.parseDouble(amountField.getText()), "Confirmed");
        list.add(b);
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
            for (int i = 0; i < list.size(); i++) {
                oos.writeObject(list.get(i));
            }
            oos.close();
            statusLabel.setText("Booking " + b.getBookingID() + " saved successfully!");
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
