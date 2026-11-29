package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class AddTourPackage
{
    @javafx.fxml.FXML
    private TextField packageNameTF;

    @javafx.fxml.FXML
    private TextField destinationtF;

    @javafx.fxml.FXML
    private Label labelTF;

    @javafx.fxml.FXML
    private TextField DurationTF;

    @javafx.fxml.FXML
    private TextField packageIDTF;

    public static ArrayList<TourPackage> packageList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleAddButtonOA(ActionEvent actionEvent) {

        if (packageIDTF.getText().isEmpty() ||
                packageNameTF.getText().isEmpty() ||
                destinationtF.getText().isEmpty() ||
                DurationTF.getText().isEmpty()) {

            labelTF.setText("Please fill all fields.");
        }

        else {

            TourPackage p = new TourPackage(
                    packageIDTF.getText(),
                    packageNameTF.getText(),
                    destinationtF.getText(),
                    DurationTF.getText()
            );

            packageList.add(p);

            labelTF.setText("Package added successfully.");

            packageNameTF.clear();
            destinationtF.clear();
            DurationTF.clear();
            packageIDTF.clear();
        }
    }
}