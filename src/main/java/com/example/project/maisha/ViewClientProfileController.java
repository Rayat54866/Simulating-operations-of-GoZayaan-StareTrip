package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.Scanner;

public class ViewClientProfileController
{

    @javafx.fxml.FXML
    private TableColumn<Client,String> AgentIDTC1;
    @javafx.fxml.FXML
    private TableColumn <Client,String>NameTC1;
    @javafx.fxml.FXML
    private TableColumn<Client,String> AdressTC2;
    @javafx.fxml.FXML
    private TableColumn<Client,String> AdressTC1;
    @javafx.fxml.FXML
    private TableColumn <Client,String>phonenumberTC2;
    @javafx.fxml.FXML
    private TableColumn <Client,String>phonenumberTC1;
    @javafx.fxml.FXML
    private TableColumn<Client,String> genderTC1;
    @javafx.fxml.FXML
    private TableColumn <Client,String>agentIDTC2;
    @javafx.fxml.FXML
    private TableColumn<Client,String> genderTC2;
    @javafx.fxml.FXML
    private TableColumn<Client,String> nameTC2;
    @javafx.fxml.FXML
    private TableColumn<Client,String> EmailTC1;
    @javafx.fxml.FXML
    private TableColumn<Client,String> EmailTC2;
    @javafx.fxml.FXML
    private TableView <Client>ClientTV2;
    @javafx.fxml.FXML
    private TableView <Client>ClientTV1;

    @javafx.fxml.FXML
    public void initialize() {
        AgentIDTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("agentID"));
        NameTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("name"));
        EmailTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("email"));
        phonenumberTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("phone"));
        genderTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("Gender"));
        AdressTC1.setCellValueFactory(new PropertyValueFactory<Client,String>("address"));


        agentIDTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("agentID"));
        nameTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("name"));
        EmailTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("email"));
        phonenumberTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("phone"));
        genderTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("gender"));
        AdressTC2.setCellValueFactory(new PropertyValueFactory<Client,String>("address"));
    }





    @javafx.fxml.FXML
    public void loadClientFromClientbinfileOA(ActionEvent actionEvent) throws IOException {
        ClientTV2.getItems().clear();
        File f = new File("Client.bin");
        if (!f.exists() || f.length() == 0) {
            return;
        }
        try (FileInputStream fis = new FileInputStream(f);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                try {
                    Client c = (Client) ois.readObject();
                    if (c != null) {
                        ClientTV2.getItems().add(c);
                    }
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void loadClientFromClientTextFileOA(ActionEvent actionEvent) {
        ClientTV1.getItems().clear();
        File f = new File("Client.txt");
        if (!f.exists()) {
            return;
        }
        try (Scanner s = new Scanner(f)) {
            while (s.hasNextLine()) {
                String str = s.nextLine().trim();
                if (str.isEmpty()) continue;
                String[] Tokens = str.split(",");
                if (Tokens.length >= 6) {
                    // Client.txt has: address, ClientID, name, email, phone, gender
                    // Constructor: (address, agentID, email, gender, name, phone)
                    Client c = new Client(
                            Tokens[0].trim(),
                            Tokens[1].trim(),
                            Tokens[3].trim(),
                            Tokens[5].trim(),
                            Tokens[2].trim(),
                            Tokens[4].trim()
                    );
                    ClientTV1.getItems().add(c);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}