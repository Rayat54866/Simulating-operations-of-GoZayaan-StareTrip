package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import static com.example.project.maisha.AddTourPackage.packageList;

public class ViewAllTourPackageController {

    @javafx.fxml.FXML
    private TableView<TourPackage> TableView;

    @javafx.fxml.FXML
    private ComboBox<String> AvailabilityComboboxs;

    @javafx.fxml.FXML
    private TableColumn<TourPackage, Double> priceTableColumn;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> durationTableColumn;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> PackageNameTableColumn;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> packageIDTableColumn;

    @javafx.fxml.FXML
    private ComboBox<String> destinationCombobox;
    @FXML
    public void handleShowButton(ActionEvent actionEvent) {
        TableView.getItems().setAll(packageList);
    }




    @javafx.fxml.FXML
    public void initialize() {

        AvailabilityComboboxs.getItems().addAll("Available", "Not Available");

        destinationCombobox.getItems().addAll("CoxBazaar", "saint Martin", "Sajek");

        packageIDTableColumn.setCellValueFactory(new PropertyValueFactory<>("packageId"));

        PackageNameTableColumn.setCellValueFactory(new PropertyValueFactory<>("packagename"));

        durationTableColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));

        priceTableColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        TableView.getItems().setAll(packageList);
    }

    @javafx.fxml.FXML
    public void HandleFilterButton(ActionEvent actionEvent) {

        TableView.getItems().clear();

        for (TourPackage p : packageList) {

            if ((AvailabilityComboboxs.getValue() == null ||
                    p.getAvailability().equals(AvailabilityComboboxs.getValue()))
                    &&
                    (destinationCombobox.getValue() == null ||
                            p.getDestination().equals(destinationCombobox.getValue()))) {

                TableView.getItems().add(p);
            }
        }
    }
}
