package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class BookingManagerDashboardController {
    private void switchScene(ActionEvent event, String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com.example.simulationofgozayaan"fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML public void goGoal1(ActionEvent e) { switchScene(e, "/BMGoal1RegisterBooking.fxml"); }
    @FXML public void goGoal2(ActionEvent e) { switchScene(e, "/BMGoal2ViewBookings.fxml"); }
    @FXML public void goGoal3(ActionEvent e) { switchScene(e, "/BMGoal3UpdateBooking.fxml"); }
    @FXML public void goGoal4(ActionEvent e) { switchScene(e, "/BMGoal4CancelBooking.fxml"); }
    @FXML public void goGoal5(ActionEvent e) { switchScene(e, "/BMGoal5ManagePackages.fxml"); }
    @FXML public void goGoal6(ActionEvent e) { switchScene(e, "/BMGoal6CheckAvailability.fxml"); }
    @FXML public void goGoal7(ActionEvent e) { switchScene(e, "/BMGoal7UpdateCustomer.fxml"); }
    @FXML public void goGoal8(ActionEvent e) { switchScene(e, "/BMGoal8BookingReport.fxml"); }
    @FXML public void goFinance(ActionEvent e) { switchScene(e, "/FinanceOfficerDashboard.fxml"); }
}
