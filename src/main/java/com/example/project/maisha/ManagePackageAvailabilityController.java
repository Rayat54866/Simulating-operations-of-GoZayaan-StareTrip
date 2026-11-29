package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import static com.example.project.maisha.AddTourPackage.packageList;


public class ManagePackageAvailabilityController
{
    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> priceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<TourPackage,String>  AvailabilityTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String>  packagenameCombobox;
    @javafx.fxml.FXML
    private ComboBox<String>  AvailabilityCombobox;
    @javafx.fxml.FXML
    private TableColumn <TourPackage,String> packagenameTableColumn;
    @javafx.fxml.FXML
    private Label labelTF;
    @javafx.fxml.FXML
    private TableView<TourPackage>  TableView;

    @javafx.fxml.FXML
    public void initialize() {
        AvailabilityCombobox.getItems().addAll("Available", "Unavailable");

        packagenameCombobox.getItems().addAll("Single", "Family");
    }

    @javafx.fxml.FXML
    public void handleUpdateAvailabilityButton(ActionEvent actionEvent) {
        TourPackage selected = TableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            labelTF.setText("Please select a package from the table");
            return;
        }

        String availability = AvailabilityCombobox.getValue();

        if (availability == null) {
            labelTF.setText("Please select availability");
            return;
        }

        selected.setAvailability(availability);

        TableView.refresh();

        labelTF.setText("Availability updated successfully");
    }


    @javafx.fxml.FXML
    public void handleShowButton(ActionEvent actionEvent) {
        String selectedPackage = packagenameCombobox.getValue();

        if (selectedPackage == null) {
            labelTF.setText("Please select a tour package");
            return;
        }

        for (TourPackage t : packageList) {
            if (t.getPackagename().equals(selectedPackage)) {

                TableView.getItems().clear();
                TableView.getItems().add(t);

                break;
            }
        }
    }

}