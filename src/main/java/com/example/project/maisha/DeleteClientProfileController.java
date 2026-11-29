package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

import static com.example.project.maisha.AddClientController.clientList;

public class DeleteClientProfileController {
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private TextField adressTF;
    @javafx.fxml.FXML
    private TextField clientIdTF;
    @javafx.fxml.FXML
    private ComboBox genderComboBox;
    @javafx.fxml.FXML
    private TextField PhoneTF;
    @javafx.fxml.FXML
    private Label labelTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleDeleteClientProfile(ActionEvent actionEvent) {
        Client selectedClient = null;

        for (Client c : clientList) {
            if (c.getAgentID().equals(clientIdTF.getText())) {
                selectedClient = c;
                break;
            }
        }

        if (selectedClient == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Client not found");
            alert.showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Client");
        confirm.setContentText("Are you sure you want to delete this client?");
        if (confirm.showAndWait().get() == ButtonType.OK){

            clientList.remove(selectedClient);

            Alert success = new Alert(Alert.AlertType.INFORMATION);
            success.setContentText("Client deleted successfully");
            success.showAndWait();

        }
    }

    @javafx.fxml.FXML
    public void handleSearchClientProfile(ActionEvent actionEvent) throws IOException {
        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream("Client.bin"));

            while (true) {
                Client c = (Client) ois.readObject();

                if (c.getAgentID().equals(clientIdTF.getText())) {

                    Client selectedClient = c;

                    nameTF.setText(c.getName());
                    PhoneTF.setText(c.getPhone());
                    emailTF.setText(c.getEmail());
                    adressTF.setText(c.getAddress());
                    genderComboBox.setValue(c.getGender());

                    labelTF.setText("Client found!");
                    ois.close();
                    return;
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}