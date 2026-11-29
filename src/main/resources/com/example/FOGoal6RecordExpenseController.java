package com.example.simulationofgozayaan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;

public class FOGoal6RecordExpenseController {
    @FXML private TextField idField, amountField;
    @FXML private ComboBox<String> catCombo;
    @FXML private DatePicker datePicker;
    @FXML private TableView<Expense> tableView;
    @FXML private TableColumn<Expense, String> colId, colCat, colDate;
    @FXML private TableColumn<Expense, Double> colAmount;
    private ArrayList<Expense> list = new ArrayList<>();

    @FXML
    public void initialize() {
        catCombo.getItems().addAll("Vendor Payout", "Marketing", "Office Operations");
        colId.setCellValueFactory(new PropertyValueFactory<Expense, String>("expenseID"));
        colCat.setCellValueFactory(new PropertyValueFactory<Expense, String>("category"));
        colAmount.setCellValueFactory(new PropertyValueFactory<Expense, Double>("amount"));
        colDate.setCellValueFactory(new PropertyValueFactory<Expense, String>("expenseDate"));

        File f = new File("expenses.bin");
        if (!f.exists()) return;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            while (true) { list.add((Expense) ois.readObject()); }
        } catch (EOFException e) { tableView.getItems().setAll(list); } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void addExpenseOnAction(ActionEvent event) {
        if (idField.getText().isEmpty() || amountField.getText().isEmpty() || catCombo.getValue() == null || datePicker.getValue() == null) return;
        list.add(new Expense(idField.getText(), catCombo.getValue(), Double.parseDouble(amountField.getText()), datePicker.getValue().toString()));
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("expenses.bin"));
            for (int i = 0; i < list.size(); i++) { oos.writeObject(list.get(i)); }
            oos.close();
            tableView.getItems().setAll(list);
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("FinanceOfficerDashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) { e.printStackTrace(); }
    }
}
