package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class deleteTourPackageController {
    @javafx.fxml.FXML
    private TableColumn<TourPackage, String> priceTAbleColumn;
    @javafx.fxml.FXML
    private TableColumn<TourPackage, String> packagenameTAbleColumn;
    @javafx.fxml.FXML
    private TableView<TourPackage> TableView;
    @javafx.fxml.FXML
    private TableColumn<TourPackage, String> packageIDTAbleColumn;
    @javafx.fxml.FXML
    private ComboBox selectPackageCombobox;

    @javafx.fxml.FXML
    public void initialize() {
        selectPackageCombobox.getItems().addAll("Cox's Bazar Tour", "Sajek Valley Tour", "Sylhet Tour", "Sundarban Tour");
    }

    @javafx.fxml.FXML
    public void handleDeleteButton(ActionEvent actionEvent) {

        if (selectPackageCombobox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a package.");
            alert.show();
            return;
        }

        selectPackageCombobox.getItems().remove(
                selectPackageCombobox.getValue());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Package removed successfully.");
        alert.show();
    }
}