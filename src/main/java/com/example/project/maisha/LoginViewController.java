package com.example.project.maisha;

import com.example.project.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginViewController {
    @javafx.fxml.FXML
    private TextField PasswordTF;
    @javafx.fxml.FXML
    private TextField IDTF;
    @javafx.fxml.FXML
    private ComboBox<String> dashboardCombobox;
    @javafx.fxml.FXML
    private Label labelTF;

    @javafx.fxml.FXML
    public void initialize() {
        dashboardCombobox.getItems().addAll("Travel Agent", "Tour Package Manage");
    }

    @javafx.fxml.FXML
    public void handleLogInButton(ActionEvent actionEvent) {
        if (dashboardCombobox.getValue() == null) {
            labelTF.setText("Please select a user");
            return;
        }
        else {
            labelTF.setText("");
        }




        try {
            FXMLLoader fxmlLoader;

            if (dashboardCombobox.getValue().equals("Travel Agent")) {
                fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/.maisha/TravelAgentDashboard.fxml"));
            } else {
                fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/.maisha/TourPackageManagerDashboard.fxml"));
            }

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();

            stage.setTitle("Hello!");
            stage.setScene(scene);

            if (dashboardCombobox.getValue().equals("Travel Agent")) {
                TravelAgentDashboardController controller = fxmlLoader.getController();
                controller.receiveiDFromController(IDTF.getText());
            }

            stage.show();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}