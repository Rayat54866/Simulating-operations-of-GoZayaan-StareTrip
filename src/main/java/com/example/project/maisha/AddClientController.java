package com.example.project.maisha;

import javafx.event.ActionEvent;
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

    @javafx.fxml.FXML
    public void HandleAddClienttToTheClientlistButton(ActionEvent actionEvent) {
        Client m = new Client(AdressTextAreaTf.getText(),ClientIDTF.getText(),emailTF.getText(),genderComboboxTF.getValue(),NameTF.getText(),phoneNumberTF.getText());
        clientList.add(m);
        ClientIDTF.clear();
        NameTF.clear();
        AdressTextAreaTf.clear();
        emailTF.clear();
        phoneNumberTF.clear();
    }

    @javafx.fxml.FXML
    public void handleAddClientToTextFileButton(ActionEvent actionEvent) {
        FileWriter fw = null;
        try{
            File f = new File("Client.txt");

            if(f.exists()){
                fw = new FileWriter(f,true);
            }
            else{
                fw = new FileWriter(f);
            }
            String str = "";
            for(Client c: clientList){
                str+=c.toString();
            }
            fw.write(str);
            fw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @javafx.fxml.FXML
    public void handleAddClientToBinFileButton(ActionEvent actionEvent) {
        try{
            File f = new File("Client.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);

            }
            else{
                fos = new FileOutputStream(f,true);
                oos = new ObjectOutputStream(fos);

            }
            for(Client c:clientList){
                oos.writeObject(c);
            }
            oos.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}