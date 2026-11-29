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

public class FOGoal8FinancialReportController {
    @FXML private TextArea reportArea;

    @FXML
    public void generateOnAction(ActionEvent event) {
        double totalRevenue = 0;
        File pf = new File("payments.bin");
        if (pf.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(pf));
                while (true) {
                    Payment p = (Payment) ois.readObject();
                    if (p.getStatus().equals("Verified")) { totalRevenue += p.getAmount(); }
                }
            } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }
        }

        double totalExpense = 0;
        File ef = new File("expenses.bin");
        if (ef.exists()) {
            try {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ef));
                while (true) {
                    Expense ex = (Expense) ois.readObject();
                    totalExpense += ex.getAmount();
                }
            } catch (EOFException e) { } catch (Exception e) { e.printStackTrace(); }
        }

        double netProfit = totalRevenue - totalExpense;
        reportArea.setText("=== FINANCIAL STATEMENT REPORT ===\n"
                + "Total Verified Revenue: " + totalRevenue + " BDT\n"
                + "Total Business Expenses: " + totalExpense + " BDT\n"
                + "----------------------------------------\n"
                + "Net Profit / Loss: " + netProfit + " BDT\n");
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
