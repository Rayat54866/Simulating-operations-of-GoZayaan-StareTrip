package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class UpdateClientProfileController
{
    @javafx.fxml.FXML
    private TextField AdressTF;
    @javafx.fxml.FXML
    private TextField NumberTF;
    @javafx.fxml.FXML
    private Label LabelTF;
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private ComboBox<String> genderCombobox;
    @javafx.fxml.FXML
    private TextField NameTF;
    @javafx.fxml.FXML
    private TextField ClientIDTF;

    Client selectedClient;

    @javafx.fxml.FXML
    public void initialize() {
        genderCombobox.getItems().addAll("Male", "Female", "Others");
    }

    @javafx.fxml.FXML
    public void handleSearchButtonOA(ActionEvent actionEvent) {

        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream("Client.bin"));

            while(true) {
                Client c = (Client) ois.readObject();

                if(c.getAgentID().equals(ClientIDTF.getText())) {

                    selectedClient = c;

                    NameTF.setText(c.getName());
                    NumberTF.setText(c.getPhone());
                    emailTF.setText(c.getEmail());
                    AdressTF.setText(c.getAddress());
                    genderCombobox.setValue(c.getGender());

                    LabelTF.setText("Client found!");
                    ois.close();
                    return;
                }
            }

        } catch(EOFException e) {
            LabelTF.setText("Client not found!");
        }
        catch(Exception e) {
            LabelTF.setText("Error: " + e.getMessage());
        }
    }

    @javafx.fxml.FXML
    public void handleClearButtonOA(ActionEvent actionEvent) {

        ClientIDTF.clear();
        NameTF.clear();
        NumberTF.clear();
        emailTF.clear();
        AdressTF.clear();
        genderCombobox.setValue(null);
        LabelTF.setText("");

        selectedClient = null;
    }

    @javafx.fxml.FXML
    public void handleSaveChangesOA(ActionEvent actionEvent) {

        if(selectedClient == null) {
            LabelTF.setText("Search a client first!");
            return;
        }

        ArrayList<Client> list = new ArrayList<>();

        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream("Client.bin"));

            while(true) {
                Client c = (Client) ois.readObject();

                if(c.getAgentID().equals(ClientIDTF.getText())) {
                    c.setName(NameTF.getText());
                    c.setPhone(NumberTF.getText());
                    c.setEmail(emailTF.getText());
                    c.setAddress(AdressTF.getText());
                    c.setGender(genderCombobox.getValue());
                }

                list.add(c);
            }

        } catch(EOFException e) {

        } catch(Exception e) {
            LabelTF.setText("Error reading file!");
            return;
        }

        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream("Client.bin"));

            for(Client c : list) {
                oos.writeObject(c);
            }

            oos.close();

            LabelTF.setText("Client updated successfully!");

        } catch(Exception e) {
            LabelTF.setText("Error saving file!");
        }
    }

    @javafx.fxml.FXML
    public void handleBackButtonOA(ActionEvent actionEvent) {

        Stage stage = (Stage) ((Node) actionEvent.getSource())
                .getScene().getWindow();

        stage.close();
    }
}