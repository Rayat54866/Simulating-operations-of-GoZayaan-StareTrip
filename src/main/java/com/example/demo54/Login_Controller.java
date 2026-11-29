package com.example.demo54;

import com.example.demo54.Rayat.User3.Visa_Service_Provider_dashboard_Controller;
import com.example.demo54.Rayat.User4.Hotel_Partner_dashboard_Controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Login_Controller
{
    @javafx.fxml.FXML
    private TextField userIDTF;
    @javafx.fxml.FXML
    private PasswordField passwordTF;
    @javafx.fxml.FXML
    private ComboBox<String> selectUserComboBox;

    @javafx.fxml.FXML
    public void initialize() {

        selectUserComboBox.getItems().add("Visa Service Provider");
        selectUserComboBox.getItems().add("Hotel Partner");

    }

    @javafx.fxml.FXML
    public void loginButtonOA(ActionEvent actionEvent) {

        String userType = selectUserComboBox.getValue();
        String userID = userIDTF.getText();
        String password = passwordTF.getText();

        try {

            if (userType == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please select a user type.");
                alert.show();
            }

            else if (userType.equals("Visa Service Provider")) {
                if (userID.equals("4567") && password.equals("4567")) {
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/demo54/User3/Visa_Service_Provider_dashboard.fxml"));
                    Scene scene = new Scene(fxmlLoader.load());
                    Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
                    stage.setTitle("GoZayaan");
                    stage.setScene(scene);
                    Visa_Service_Provider_dashboard_Controller controller = fxmlLoader.getController();
                    controller.receiveIdFromLoginController(userID);
                    stage.show();
                }
                else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Invalid ID or Password.");
                    alert.show();
                }
            }
            else if (userType.equals("Hotel Partner")) {
                if (userID.equals("2345") && password.equals("2345")) {
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/demo54/User4/Hotel_Partner_dashboard.fxml"));
                    Scene scene = new Scene(fxmlLoader.load());
                    Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
                    stage.setTitle("GoZayaan");
                    stage.setScene(scene);
                    Hotel_Partner_dashboard_Controller controller = fxmlLoader.getController();
                    controller.receiveIdFromLoginController(userID);
                    stage.show();
                }
                else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Invalid ID or Password.");
                    alert.show();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}