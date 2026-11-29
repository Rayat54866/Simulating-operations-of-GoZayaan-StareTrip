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

public class FOGoal3VerifyPaymentController {
    @FXML private TextField payIdField;
    @FXML private Label msgLabel;

    private void updateStatus(String newStatus) {
        File f = new File("payments.bin");
        if (!f.exists()) { msgLabel.setText("No payments found!"); return; }
        ArrayList<Payment> list = new ArrayList<>();
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) { list.add((Payment) ois.readObject()); }
        } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }

        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getPaymentID().equalsIgnoreCase(payIdField.getText())) {
                list.get(i).setStatus(newStatus);
                found = true;
            }
        }
        if (found) {
            try {
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
                for (int i = 0; i < list.size(); i++) { oos.writeObject(list.get(i)); }
                oos.close();
                msgLabel.setText("Payment marked as " + newStatus + "!");
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            msgLabel.setText("Payment ID not found!");
        }
    }

    @FXML public void approveOnAction(ActionEvent e) { updateStatus("Verified"); }
    @FXML public void rejectOnAction(ActionEvent e) { updateStatus("Rejected"); }

    @FXML
    public void backOnAction(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("FinanceOfficerDashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
