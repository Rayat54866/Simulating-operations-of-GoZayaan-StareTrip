package com.example.demo54;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class AddAirlineController
{
    @javafx.fxml.FXML
    private TextField airlineCodeTF;
    @javafx.fxml.FXML
    private TextField contactNumberTF;
    @javafx.fxml.FXML
    private TableView<AddAirline> addAirlineTV;
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private TableColumn<AddAirline,String> emailTC;
    @javafx.fxml.FXML
    private TableColumn<AddAirline,String> airlineCodeTC;
    @javafx.fxml.FXML
    private TableColumn<AddAirline,String> airlineNameTC;
    @javafx.fxml.FXML
    private TableColumn<AddAirline,Integer> contactNumTC;
    @javafx.fxml.FXML
    private TextField airlineNameTF;

    ArrayList<AddAirline> addAirline= new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        airlineCodeTC.setCellValueFactory(new PropertyValueFactory<>("airlineName"));
        airlineCodeTC.setCellValueFactory(new PropertyValueFactory<>("airlineCode"));
        contactNumTC.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));


    }

    @javafx.fxml.FXML
    public void handleSubmitButton() {
        String airlineName = airlineNameTF.getText();
        String airlineCode = airlineCodeTF.getText();
        int contactNumber = Integer.parseInt(contactNumberTF.getText());
        String email = emailTF.getText();

        AddAirline a = new AddAirline(airlineName,airlineCode,contactNumber,email);
        addAirline.add(a);


    }
}