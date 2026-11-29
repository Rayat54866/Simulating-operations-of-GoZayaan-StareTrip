package com.example.project.maisha;

import com.example.project.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;

public class TourPackageManagerDashboardController
{

    @FXML
    private BorderPane DashboardBoarderpane;

    @javafx.fxml.FXML
    public void initialize() {
    }


    @javafx.fxml.FXML
    public void logout(ActionEvent actionEvent) {
    }


    @javafx.fxml.FXML
    public void managePAckageAvailability(ActionEvent actionEvent) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(
                        HelloApplication.class.getResource("ManagePackageAvailability.fxml"));

                DashboardBoarderpane.setCenter(fxmlLoader.load());

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

    }

    @javafx.fxml.FXML
    public void ViewTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("ViewAllTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void searchPackageBydestination(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("PackageSearchByDestination.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void addNewTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("AddTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void updatePackageInformation(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("UpdateTourPackageInfo.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    @FXML
    public void searchTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("SearchTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void viewAllTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("ViewAllTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void ViewTotalTourPackage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("ViewTotalTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    public void deleteTourPackageButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    HelloApplication.class.getResource("deleteTourPackage.fxml"));

            DashboardBoarderpane.setCenter(fxmlLoader.load());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}