package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;

public class SearchClientController
{
    @javafx.fxml.FXML
    private TableColumn<Client,String> genderTC;
    @javafx.fxml.FXML
    private TableColumn<Client,String> nameTC;
    @javafx.fxml.FXML
    private TableView<Client> tableViewTF;
    @javafx.fxml.FXML
    private TableColumn<Client,String> emailTC;
    @javafx.fxml.FXML
    private TableColumn<Client,String> numberTC;
    @javafx.fxml.FXML
    private TextField AgentIDTF;
    @javafx.fxml.FXML
    private TableColumn<Client,String> AdressTC;

    ArrayList<Client> clientList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        numberTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        AdressTC.setCellValueFactory(new PropertyValueFactory<>("address"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));
        genderTC.setCellValueFactory(new PropertyValueFactory<>("gender"));

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Client.bin"));

            while(true) {
                Client c = (Client) ois.readObject();
                clientList.add(c);
            }

        } catch (EOFException e) {

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleClientProfileButton(ActionEvent actionEvent) {

        String id = AgentIDTF.getText();

        tableViewTF.getItems().clear();

        for(Client c : clientList) {

            if(c.getAgentID().equals(id)) {
                tableViewTF.getItems().add(c);
            }
        }

        if(tableViewTF.getItems().isEmpty()) {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("No client found");
            a.showAndWait();
        }
    }
}