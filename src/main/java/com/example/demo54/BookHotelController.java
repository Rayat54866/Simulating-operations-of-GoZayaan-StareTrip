package com.example.demo54;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class BookHotelController
{
    @javafx.fxml.FXML
    private TableColumn<BookHotel,Integer> priceTC;
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private ComboBox<String> genderCMB;
    @javafx.fxml.FXML
    private ComboBox<String> selectHotelCMB;
    @javafx.fxml.FXML
    private TableColumn<BookHotel,Integer> noOfRoomsTC;
    @javafx.fxml.FXML
    private ComboBox<String> priceByRoomTypeCMB;
    @javafx.fxml.FXML
    private TableView<BookHotel> bookingSummaryTV;
    @javafx.fxml.FXML
    private TableColumn<BookHotel,String> hotelNameTC;
    @javafx.fxml.FXML
    private TextField contactNumberTF;
    @javafx.fxml.FXML
    private TableColumn<BookHotel,Integer> totalDaysOfStayTC;
    @javafx.fxml.FXML
    private TextField ageTF;
    @javafx.fxml.FXML
    private ComboBox<String> roomTypeCMB;
    @javafx.fxml.FXML
    private TextField noOfRoomsTF;
    @javafx.fxml.FXML
    private TableColumn<BookHotel,String> roomTypeTC;
    @javafx.fxml.FXML
    private TextField daysOfStayTF;

    @javafx.fxml.FXML
    public void initialize() {
        selectHotelCMB.getItems().addAll("Four Seasons","Holiday Inn","The Savoy","The Westin");
        roomTypeCMB.getItems().addAll("Deluxe","Premier","Royal");
        priceByRoomTypeCMB.getItems().addAll("Deluxe-$1000","premier-$850","Royal-1200");
        genderCMB.getItems().addAll("Female","Male");

        hotelNameTC.setCellValueFactory(new PropertyValueFactory<>("hotelName"));
        roomTypeTC.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        noOfRoomsTC.setCellValueFactory(new PropertyValueFactory<>("numberOfRooms"));
        totalDaysOfStayTC.setCellValueFactory(new PropertyValueFactory<>("daysOfStay"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("priceByRoomType"));

    }

    @javafx.fxml.FXML
    public void handleBookNowButton() {
    }
}