package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class ViewTotalTourPackageController
{
    @javafx.fxml.FXML
    private Label labelTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handletotalTourPAckageoA(ActionEvent actionEvent) {

        if (AddTourPackage.packageList.isEmpty()) {
            labelTF.setText("No tour packages available");
        }
        else {
            int total = AddTourPackage.packageList.size();
            labelTF.setText("Total Tour Packages: " + total);
        }
    }
}