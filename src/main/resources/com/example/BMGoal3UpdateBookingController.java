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

public class BMGoal3UpdateBookingController {
    @FXML private TextField bkIdField, newPkgField;
    @FXML private DatePicker newDatePicker;
    @FXML private Label msgLabel;

    @FXML
    public void updateOnAction(ActionEvent event) {
        File f = new File("bookings.bin");
        if (!f.exists() || newDatePicker.getValue() == null) {
            msgLabel.setText("Invalid input or no records!");
            return;
        }
        ArrayList<Booking> list = new ArrayList<>();
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) {
                list.add((Booking) ois.readObject());
            }
        } catch (EOFException e) {
        } catch (Exception e) {
            e.printStackTrace();
        }

        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getBookingID().equalsIgnoreCase(bkIdField.getText())) {
                list.get(i).setTravelDate(newDatePicker.getValue().toString());
                if (!newPkgField.getText().isEmpty()) {
                    list.get(i).setPackageID(newPkgField.getText());
                }
                found = true;
            }
        }
        if (found) {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
                for (int i = 0; i < list.size(); i++) {
                    oos.writeObject(list.get(i));
                }
                oos.close();
                msgLabel.setText("Booking updated successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            msgLabel.setText("Booking ID not found!");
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
