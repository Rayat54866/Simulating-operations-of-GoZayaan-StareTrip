package com.example.project.maisha;

import java.io.*;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import static com.example.project.maisha.AddClientController.clientList;

public class ClientByGenderController{

    @javafx.fxml.FXML
    private TableColumn<Client,String> phoneNumberTableView;
    @javafx.fxml.FXML
    private ComboBox<String> GenderComboBoxTf;
    @javafx.fxml.FXML
    private TableColumn<Client,String> nameTableView;
    @javafx.fxml.FXML
    private TableColumn<Client,String> IDTableView;
    @javafx.fxml.FXML
    private TableView<Client> TableView;

    @javafx.fxml.FXML
    public void initialize() {

        GenderComboBoxTf.getItems().addAll("Male","Female","Others");
        IDTableView.setCellValueFactory(new PropertyValueFactory<>("agentID"));
        nameTableView.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneNumberTableView.setCellValueFactory(new PropertyValueFactory<>("phone"));

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Client.bin"));

            while(true) {
                Client c = (Client) ois.readObject();
                clientList.add(c);
            }

        } catch(EOFException e) {

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleFilterByGenderButtonOA(ActionEvent actionEvent) {

        String gender = GenderComboBoxTf.getValue();

        if(gender == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a gender");
            a.showAndWait();
            return;
        }

        TableView.getItems().clear();

        for(Client c : clientList) {

            if(c.getGender().equalsIgnoreCase(gender)) {
                TableView.getItems().add(c);
            }
        }
    }
}