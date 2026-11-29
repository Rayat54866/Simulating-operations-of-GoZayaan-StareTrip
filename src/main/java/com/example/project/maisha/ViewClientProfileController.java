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
    public void loadClientFromClientbinfileOA(ActionEvent actionEvent)throws IOException {
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try{
            File f = new File("Client.bin");
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while(true){
                ClientTV2.getItems().add((Client)ois.readObject());
            }
        } catch (Exception e){
            ois.close();


        }
    }

    @javafx.fxml.FXML
    public void loadClientFromClientTextFileOA(ActionEvent actionEvent) {
        try{
            File f = new File( "Client.txt");
            Scanner s = new Scanner(f);
            String str = "";
            String [] Tokens ;
            while (s.hasNextLine()){
                str = s.nextLine();
                Tokens = str.split(",");
                Client c = new Client(
                        // public Client(String address, String agentID, String email, String gender, String name, String phone)
                        Tokens [0],
                        Tokens [1],
                        Tokens [2],
                        Tokens [3],
                        Tokens [4],
                        Tokens [5]
                );
                ClientTV1.getItems().add(c);


            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}