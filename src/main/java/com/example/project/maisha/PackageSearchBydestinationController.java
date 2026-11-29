package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PackageSearchBydestinationController
{
    @javafx.fxml.FXML
    private TableColumn<TourPackage,Double> priceTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> destinationTF;
    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> durationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> packageNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn <TourPackage,String>packageIDTableColumn;
    @javafx.fxml.FXML
    private TableView<TourPackage> TableView;

    @javafx.fxml.FXML
    public void initialize() {
        destinationTF.getItems().addAll("Cox's Bazar", "Sajek", "Sylhet", "Saint Martin");

        packageIDTableColumn.setCellValueFactory(new PropertyValueFactory<>("packageId"));
        packageNameTableColumn.setCellValueFactory(new PropertyValueFactory<>("packagename"));
        durationTableColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));
        priceTableColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

    }

    @javafx.fxml.FXML
    public void handleSearchButton(ActionEvent actionEvent) {
        String destination = destinationTF.getValue();

        if (destination == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a destination.");
            alert.showAndWait();
            return;
        }

        TableView.getItems().clear();

        for (TourPackage p : AddTourPackage.packageList) {

            if (p.getDestination().equalsIgnoreCase(destination)) {
                TableView.getItems().add(p);
            }
        }

        if (TableView.getItems().isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No matching package found.");
            alert.showAndWait();
        }
    }
}