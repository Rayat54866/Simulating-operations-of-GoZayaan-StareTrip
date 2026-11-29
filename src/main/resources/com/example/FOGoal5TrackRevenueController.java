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

public class FOGoal5TrackRevenueController {
    @FXML private TextArea revenueArea;

    @FXML
    public void calculateOnAction(ActionEvent event) {
        ArrayList<Payment> list = new ArrayList<>();
        File f = new File("payments.bin");
        if (f.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                while (true) { list.add((Payment) ois.readObject()); }
            } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }
        }
        double verifiedTotal = 0;
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getStatus().equals("Verified")) {
                verifiedTotal += list.get(i).getAmount();
                count++;
            }
        }
        revenueArea.setText("=== BOOKING REVENUE SUMMARY ===\n"
                + "Total Verified Transactions: " + count + "\n"
                + "Total Verified Revenue: " + verifiedTotal + " BDT\n");
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("FinanceOfficerDashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
