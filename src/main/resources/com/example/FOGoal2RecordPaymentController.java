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

public class FOGoal2RecordPaymentController {
    @FXML private TextField payIdField, bkIdField, amountField;
    @FXML private ComboBox<String> methodCombo;
    @FXML private DatePicker datePicker;
    @FXML private Label msgLabel;

    @FXML
    public void initialize() {
        methodCombo.getItems().addAll("bKash", "Nagad", "Card", "Bank Transfer");
    }

    @FXML
    public void savePaymentOnAction(ActionEvent event) {
        if (payIdField.getText().isEmpty() || amountField.getText().isEmpty() || methodCombo.getValue() == null || datePicker.getValue() == null) {
            msgLabel.setText("Error: Fill all fields!");
            return;
        }
        ArrayList<Payment> list = new ArrayList<>();
        File f = new File("payments.bin");
        if (f.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                while (true) { list.add((Payment) ois.readObject()); }
            } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }
        }
        Payment p = new Payment(payIdField.getText(), bkIdField.getText(), Double.parseDouble(amountField.getText()), methodCombo.getValue(), "Pending", datePicker.getValue().toString());
        list.add(p);
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
            for (int i = 0; i < list.size(); i++) { oos.writeObject(list.get(i)); }
            oos.close();
            msgLabel.setText("Payment " + p.getPaymentID() + " saved!");
        } catch (Exception e) { e.printStackTrace(); }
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
