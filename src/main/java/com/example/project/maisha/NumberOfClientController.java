package com.example.project.maisha;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import static com.example.project.maisha.AddClientController.clientList;
public class NumberOfClientController
{
    @javafx.fxml.FXML
    private Label labeltotalCount;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleShowTotalClientsButton(ActionEvent actionEvent) {

        int total = clientList.size();

        labeltotalCount.setText("Total Clients: " + total);
    }
}