package com.example.demo54;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class AddFlightScheduleController
{
    @javafx.fxml.FXML
    private TextField destinationTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,Integer> fareTC;
    @javafx.fxml.FXML
    private TextField flightNumTF;
    @javafx.fxml.FXML
    private TextField seatCapacityTF;
    @javafx.fxml.FXML
    private TextField arrivalTimeTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,String> depCityTC;
    @javafx.fxml.FXML
    private TextField departureTimeTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,String> destinationTC;
    @javafx.fxml.FXML
    private TableView<AddFlightSchedule> addFlightScheduleTV;
    @javafx.fxml.FXML
    private TextField fareTF;
    @javafx.fxml.FXML
    private TextField departureCityTF;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,String> arrivalTimeTC;
    @javafx.fxml.FXML
    private DatePicker departureDateDP;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,String> flightNoTC;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,Integer> seatCapTC;
    @javafx.fxml.FXML
    private TableColumn<AddFlightSchedule,LocalDate>depDateTC;

    ArrayList<AddFlightSchedule> fs = new ArrayList<>();


    @javafx.fxml.FXML
    public void initialize() {
        flightNoTC.setCellValueFactory(new PropertyValueFactory<>("flightNo"));
        depCityTC.setCellValueFactory(new PropertyValueFactory<>("departureCity"));
        destinationTC.setCellValueFactory(new PropertyValueFactory<>("destination"));
        seatCapTC.setCellValueFactory(new PropertyValueFactory<>("seatCapacity"));
        depDateTC.setCellValueFactory(new PropertyValueFactory<>("departureDate"));
        arrivalTimeTC.setCellValueFactory(new PropertyValueFactory<>("arrivalTime"));
        fareTC.setCellValueFactory(new PropertyValueFactory<>("fare"));





    }

    @javafx.fxml.FXML
    public void handleAddFligthButton() {
        String flightNo = flightNumTF.getText();
        String departureCity = departureCityTF.getText();
        String destination = destinationTF.getText();
        int seatCapacity = Integer.parseInt(seatCapacityTF.getText());
        LocalDate departureDate = departureDateDP.getValue();
        String departureTime = departureTimeTF.getText();
        String arrivalTime = arrivalTimeTF.getText();
        int fare = Integer.parseInt(fareTF.getText());

        AddFlightSchedule f = new AddFlightSchedule(flightNo,departureCity,destination,seatCapacity,departureDate,departureTime,arrivalTime, fare);
        fs.add(f);
    }
}