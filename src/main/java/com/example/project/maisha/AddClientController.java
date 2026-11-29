package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;

public class AddClientController
{
    @javafx.fxml.FXML
    private TextField emailTF;
    @javafx.fxml.FXML
    private ComboBox<String> genderComboboxTF;
    @javafx.fxml.FXML
    private TextField phoneNumberTF;
    @javafx.fxml.FXML
    private TextField NameTF;
    @javafx.fxml.FXML
    private TextArea AdressTextAreaTf;
    @javafx.fxml.FXML
    private TextField ClientIDTF;
    public static ArrayList<Client> clientList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        genderComboboxTF.getItems().addAll("Male","Female","Others");
    }

    private Client createClientFromFields() {
        String id = ClientIDTF.getText() != null ? ClientIDTF.getText().trim() : "";
        String name = NameTF.getText() != null ? NameTF.getText().trim() : "";
        String email = emailTF.getText() != null ? emailTF.getText().trim() : "";
        String phone = phoneNumberTF.getText() != null ? phoneNumberTF.getText().trim() : "";
        String gender = genderComboboxTF.getValue();
        String address = AdressTextAreaTf.getText() != null ? AdressTextAreaTf.getText().trim() : "";

        if (id.isEmpty() && name.isEmpty() && email.isEmpty() && phone.isEmpty()) {
            return null;
        }
        return new Client(address, id, email, gender, name, phone);
    }

    private void clearFields() {
        ClientIDTF.clear();
        NameTF.clear();
        AdressTextAreaTf.clear();
        emailTF.clear();
        phoneNumberTF.clear();
        genderComboboxTF.setValue(null);
    }

    @javafx.fxml.FXML
    public void HandleAddClienttToTheClientlistButton(ActionEvent actionEvent) {
        Client m = createClientFromFields();
        if (m == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill in the client details first.");
            alert.showAndWait();
            return;
        }
        clientList.add(m);
        clearFields();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Client added to temporary list! Total in list: " + clientList.size());
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void handleAddClientToTextFileButton(ActionEvent actionEvent) {
        if (clientList.isEmpty()) {
            Client m = createClientFromFields();
            if (m != null) {
                clientList.add(m);
            }
        }

        if (clientList.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("No client to add. Please enter client details or add to list first.");
            alert.showAndWait();
            return;
        }

        try (FileWriter fw = new FileWriter("Client.txt", true)) {
            for (Client c : clientList) {
                fw.write(c.toString());
            }
            int count = clientList.size();
            clientList.clear();
            clearFields();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Successfully added " + count + " client(s) to Client.txt!");
            alert.showAndWait();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Failed to write to Client.txt: " + e.getMessage());
            alert.showAndWait();
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void handleAddClientToBinFileButton(ActionEvent actionEvent) {
        if (clientList.isEmpty()) {
            Client m = createClientFromFields();
            if (m != null) {
                clientList.add(m);
            }
        }

        if (clientList.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("No client to add. Please enter client details or add to list first.");
            alert.showAndWait();
            return;
        }

        try {
            File f = new File("Client.bin");
            FileOutputStream fos;
            ObjectOutputStream oos;
            if (f.exists() && f.length() > 0) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            for (Client c : clientList) {
                oos.writeObject(c);
            }
            oos.flush();
            oos.close();
            fos.close();

            int count = clientList.size();
            clientList.clear();
            clearFields();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Successfully added " + count + " client(s) to Client.bin!");
            alert.showAndWait();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Failed to write to Client.bin: " + e.getMessage());
            alert.showAndWait();
            throw new RuntimeException(e);
        }
    }
}