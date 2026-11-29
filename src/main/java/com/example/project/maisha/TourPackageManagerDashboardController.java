package com.example.project.maisha;

import com.example.project.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class TourPackageManagerDashboardController
{

    @FXML
    private BorderPane DashboardBoarderpane;

    @javafx.fxml.FXML
    public void initialize() {
    }


    @javafx.fxml.FXML
    public void logout(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/loginView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @javafx.fxml.FXML
    public void managePAckageAvailability(ActionEvent actionEvent) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(
                        HelloApplication.class.getResource("/com/example/.maisha/ManagePackageAvailability.fxml"));

                DashboardBoarderpane.setCenter(fxmlLoader.load());

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

    }

    @javafx.fxml.FXML
    public void ViewTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/ViewAllTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void searchPackageBydestination(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/PackageSearchByDestination.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void addNewTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/AddTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void updatePackageInformation(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/UpdateTourPackageInfo.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    @FXML
    public void searchTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/SearchTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void viewAllTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/ViewAllTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void ViewTotalTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/ViewTotalTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    public void deleteTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/.maisha/deleteTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}