package com.example.simulationofgozayaan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FinanceOfficerDashboardController {
    private void switchScene(ActionEvent event, String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML public void goGoal1(ActionEvent e) { switchScene(e, "FOGoal1ViewPayments.fxml"); }
    @FXML public void goGoal2(ActionEvent e) { switchScene(e, "FOGoal2RecordPayment.fxml"); }
    @FXML public void goGoal3(ActionEvent e) { switchScene(e, "FOGoal3VerifyPayment.fxml"); }
    @FXML public void goGoal4(ActionEvent e) { switchScene(e, "FOGoal4GenerateInvoice.fxml"); }
    @FXML public void goGoal5(ActionEvent e) { switchScene(e, "FOGoal5TrackRevenue.fxml"); }
    @FXML public void goGoal6(ActionEvent e) { switchScene(e, "FOGoal6RecordExpense.fxml"); }
    @FXML public void goGoal7(ActionEvent e) { switchScene(e, "FOGoal7MonitorTransactions.fxml"); }
    @FXML public void goGoal8(ActionEvent e) { switchScene(e, "FOGoal8FinancialReport.fxml"); }
    @FXML public void goBookingManager(ActionEvent e) { switchScene(e, "BookingManagerDashboard.fxml"); }
}
