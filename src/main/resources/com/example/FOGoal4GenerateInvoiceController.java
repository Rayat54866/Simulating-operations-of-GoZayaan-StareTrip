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

public class FOGoal4GenerateInvoiceController {
    @FXML private TextField invIdField, bkIdField;
    @FXML private TextArea invoiceArea;

    @FXML
    public void generateOnAction(ActionEvent event) {
        File f = new File("bookings.bin");
        if (!f.exists()) { invoiceArea.setText("No bookings found!"); return; }
        ArrayList<Booking> list = new ArrayList<>();
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) { list.add((Booking) ois.readObject()); }
        } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }

        for (int i = 0; i < list.size(); i++) {
            Booking b = list.get(i);
            if (b.getBookingID().equalsIgnoreCase(bkIdField.getText())) {
                double tax = b.getTotalAmount() * 0.05;
                double net = b.getTotalAmount() + tax;
                Invoice inv = new Invoice(invIdField.getText(), b.getBookingID(), tax, net);
                saveInvoice(inv);
                invoiceArea.setText("=== CUSTOMER INVOICE ===\n"
                        + "Invoice ID: " + inv.getInvoiceID() + "\n"
                        + "Booking ID: " + b.getBookingID() + "\n"
                        + "Customer ID: " + b.getCustomerID() + "\n"
                        + "Base Fare: " + b.getTotalAmount() + " BDT\n"
                        + "VAT / Tax (5%): " + tax + " BDT\n"
                        + "Net Payable: " + net + " BDT\n");
                return;
            }
        }
        invoiceArea.setText("Booking ID not found!");
    }

    private void saveInvoice(Invoice inv) {
        ArrayList<Invoice> invList = new ArrayList<>();
        File f = new File("invoices.bin");
        if (f.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                while (true) { invList.add((Invoice) ois.readObject()); }
            } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }
        }
        invList.add(inv);
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
            for (int i = 0; i < invList.size(); i++) { oos.writeObject(invList.get(i)); }
            oos.close();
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
