package com.example.demo54;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Hotel_Partner_dashboard_Controller
{
    @javafx.fxml.FXML
    private Label loggedInUserIDLabel;
    @javafx.fxml.FXML
    private BorderPane hotelPartnerDashboardBorderPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void roomTypesButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Room_Types_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void hotelCountButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Hotel_Count_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void availableHotelButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Available_Hotels_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void addHotelListingButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Add_Hotel_Listing_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("GoZayaan");
        stage.setScene(scene);
        stage.show();
    } catch (Exception e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void availableRoomCountButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Available_Room_Count_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void hotelLocationButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Hotel_Location_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    @javafx.fxml.FXML
    public void viewListingsButtonOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("View_Listings_View.fxml"));
        hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
    }
    catch (IOException e) {
        //
    }
    }

    public void receiveIdFromLoginController(String Id){
        loggedInUserIDLabel.setText(Id);

    }

    @javafx.fxml.FXML
    public void hotelCatagoryButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Hotel_Ratings_View.fxml"));
            hotelPartnerDashboardBorderPane.setCenter(fxmlLoader.load());
        }
        catch (IOException e) {
            //
        }
    }
}