package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class AddFlightRouteController
{
    @javafx.fxml.FXML
    private TableColumn<AddFlightRoute,String> flightDurationTC;
    @javafx.fxml.FXML
    private TextField depCityTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightRoute,String> depCityTC;
    @javafx.fxml.FXML
    private TextField distanceTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightRoute,Integer> distanceTC;
    @javafx.fxml.FXML
    private TableColumn<AddFlightRoute,String> desCityTC;
    @javafx.fxml.FXML
    private TextField desCityTF;
    @javafx.fxml.FXML
    private TableView<AddFlightRoute> flightRouteTV;
    @javafx.fxml.FXML
    private TextField flightDurationTF;

    ArrayList<AddFlightRoute> fr = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        depCityTC.setCellValueFactory(new PropertyValueFactory<>("departureCity"));
        desCityTC.setCellValueFactory(new PropertyValueFactory<>("destinationCity"));
        flightDurationTC.setCellValueFactory(new PropertyValueFactory<>("estFlightDuration"));
        distanceTC.setCellValueFactory(new PropertyValueFactory<>("distance"));

    }

    @javafx.fxml.FXML
    public void handleSubmitButton() {
        String depC = depCityTF.getText();
        String desC = desCityTF.getText();
        String flightDuration = flightDurationTF.getText();
        int distance = Integer.parseInt(distanceTF.getText());

        AddFlightRoute route = new AddFlightRoute(depC,desC,flightDuration,distance);
        fr.add(route);
    }
}