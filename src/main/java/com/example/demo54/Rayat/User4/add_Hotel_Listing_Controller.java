package com.example.demo54.Rayat.User4;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class add_Hotel_Listing_Controller {
    @javafx.fxml.FXML
    private TextField contactNumberTF;
    @javafx.fxml.FXML
    private ComboBox<String> hotelCatagoryCB;
    @javafx.fxml.FXML
    private TextField cityNameTF;
    @javafx.fxml.FXML
    private TextField hotelNameTF;
    @javafx.fxml.FXML
    private CheckBox isAvailableCheckBox;
    @javafx.fxml.FXML
    private TextField numberOfRoomsTF;
    @javafx.fxml.FXML
    private ComboBox<String> roomTypeCB;

    @javafx.fxml.FXML
    public void initialize() {

        hotelCatagoryCB.getItems().add("3 Star");
        hotelCatagoryCB.getItems().add("4 Star");
        hotelCatagoryCB.getItems().add("5 Star");

        roomTypeCB.getItems().add("Single");
        roomTypeCB.getItems().add("Double");
        roomTypeCB.getItems().add("Deluxe");
        roomTypeCB.getItems().add("Suite");


    }

    @javafx.fxml.FXML
    public void addHotelListingButtonOA(ActionEvent actionEvent) {

        String hotelName = hotelNameTF.getText();
        String category = hotelCatagoryCB.getValue();
        String city = cityNameTF.getText();
        String contact = contactNumberTF.getText();

        String roomType = roomTypeCB.getValue();
        int numberOfRooms = Integer.parseInt(numberOfRoomsTF.getText());

        boolean available = isAvailableCheckBox.isSelected();

        if (hotelName.isEmpty() || category == null || city.isEmpty() || contact.isEmpty() || roomType == null || numberOfRooms <= 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all information correctly.");
            alert.show();

        }
        else {

            Hotel hotel = new Hotel(
                    hotelName,
                    category,
                    city,
                    contact,
                    roomType,
                    numberOfRooms,
                    available
                        );

            Hotel_Data.hotelList.add(hotel);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Hotel listing added successfully!");
            alert.show();

            hotelNameTF.clear();
            cityNameTF.clear();
            contactNumberTF.clear();
            numberOfRoomsTF.clear();

            hotelCatagoryCB.setValue(null);
            roomTypeCB.setValue(null);
            isAvailableCheckBox.setSelected(false);
        }
    }
}