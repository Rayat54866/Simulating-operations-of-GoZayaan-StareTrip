package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import static com.example.project.maisha.AddTourPackage.packageList;

public class UpdateTourPackageInfoController
{
    @javafx.fxml.FXML
    private TextField packagenameTF;
    @javafx.fxml.FXML
    private Label LabelTF;
    @javafx.fxml.FXML
    private TextField destinationTF;
    @javafx.fxml.FXML
    private TextField DurationTF;
    private TourPackage selectedPackage;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void HandleSaveChangesButton(ActionEvent actionEvent) {
        if (packageList.isEmpty()) {
            LabelTF.setText("No package found.");
            return;
        }

        selectedPackage = packageList.get(0);

        if (packagenameTF.getText().isEmpty() ||
                destinationTF.getText().isEmpty() ||
                DurationTF.getText().isEmpty()) {

            LabelTF.setText("Please fill all fields.");

        } else {

            selectedPackage.setPackagename(packagenameTF.getText());
            selectedPackage.setDestination(destinationTF.getText());
            selectedPackage.setDuration(DurationTF.getText());

            LabelTF.setText("Package updated successfully.");
        }
    }
}