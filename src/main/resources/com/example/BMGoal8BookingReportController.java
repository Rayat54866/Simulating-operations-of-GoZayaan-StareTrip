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

public class BMGoal8BookingReportController {
    @FXML private TextArea reportArea;

    @FXML
    public void generateOnAction(ActionEvent event) {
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
        int confirmed = 0;
        int cancelled = 0;
        double revenue = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getStatus().equals("Confirmed")) {
                confirmed++;
                revenue += list.get(i).getTotalAmount();
            } else {
                cancelled++;
            }
        }
        reportArea.setText("=== BOOKING SUMMARY REPORT ===\n"
                + "Total Reservations: " + list.size() + "\n"
                + "Confirmed Bookings: " + confirmed + "\n"
                + "Cancelled Bookings: " + cancelled + "\n"
                + "Total Confirmed Value: " + revenue + " BDT\n");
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
