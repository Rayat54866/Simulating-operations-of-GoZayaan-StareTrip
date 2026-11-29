package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
public class ClientContactInformationController
{
    @javafx.fxml.FXML
    private TableColumn<Client,String> numbertableView;
    @javafx.fxml.FXML
    private TableColumn <Client,String>nametableView;
    @javafx.fxml.FXML
    private TableView <Client>tableView;
    @javafx.fxml.FXML
    private TableColumn<Client,String> emailtableView;

    @javafx.fxml.FXML
    public void initialize() {
        nametableView.setCellValueFactory(new PropertyValueFactory<Client,String>("name"));
        numbertableView.setCellValueFactory(new PropertyValueFactory<Client,String>("phone"));
        emailtableView.setCellValueFactory(new PropertyValueFactory<Client,String>("email"));
    }

    @javafx.fxml.FXML
    public void handleClientInformationButton(ActionEvent actionEvent)throws IOException {
        tableView.getItems().clear();

        try {
            FileInputStream fis = new FileInputStream("Client.bin");
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    Client c = (Client) ois.readObject();
                    tableView.getItems().add(c);
                } catch (EOFException e) {
                    break;
                }
            }

            ois.close();
            fis.close();

            if (tableView.getItems().isEmpty()) {
                System.out.println("No client information found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}