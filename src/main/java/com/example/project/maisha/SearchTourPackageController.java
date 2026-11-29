package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;

import static com.example.project.maisha.AddTourPackage.packageList;

public class SearchTourPackageController
{
    @javafx.fxml.FXML
    private TextField packagenameTF;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> destiantionTableColumn;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,Double> priceTableColumn;

    @javafx.fxml.FXML
    private TableColumn<TourPackage,String> durationTableColumn;

    @javafx.fxml.FXML
    private TableView<TourPackage> tableView;

    @javafx.fxml.FXML
    private Label messageLabel;

    @javafx.fxml.FXML
    public void initialize() {

        destiantionTableColumn.setCellValueFactory(
                new PropertyValueFactory<>("destination"));

        durationTableColumn.setCellValueFactory(
                new PropertyValueFactory<>("duration"));

        priceTableColumn.setCellValueFactory(
                new PropertyValueFactory<>("price"));
    }

    @javafx.fxml.FXML
    public void handleSaerchTourPackage(ActionEvent actionEvent) {

        String name = packagenameTF.getText();

        tableView.getItems().clear();

        if (name.isEmpty()) {
            messageLabel.setText("Please enter package name.");
            return;
        }

        for (TourPackage p : packageList) {

            if (p.getPackagename().equalsIgnoreCase(name)) {

                tableView.getItems().add(p);
            }
        }

        if (tableView.getItems().isEmpty()) {
            messageLabel.setText("Package not found.");
        }
        else {
            messageLabel.setText("Package found successfully.");
        }
    }
}