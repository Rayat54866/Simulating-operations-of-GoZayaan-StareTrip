package com.example.demo54;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class add_Hotel_Listing_Controller
{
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
    public void initialize() {

        hotelCatagoryCB.getItems().add("3 Star");
        hotelCatagoryCB.getItems().add("4 Star");
        hotelCatagoryCB.getItems().add("5 Star");


    }

    @javafx.fxml.FXML
    public void addHotelListingButtonOA(ActionEvent actionEvent) {

        String hotelName = hotelNameTF.getText();
        String category = hotelCatagoryCB.getValue();
        String city = cityNameTF.getText();
        String contact = contactNumberTF.getText();
        boolean available = isAvailableCheckBox.isSelected();

        if (hotelName.isEmpty() || category == null ||
                city.isEmpty() || contact.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all the information.");
            alert.show();

        }

        else {

            Hotel hotel = new Hotel(
                    hotelName, category, city, contact, available
            );

            Hotel_Data.hotelList.add(hotel);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Hotel listing added successfully!");
            alert.show();

            hotelNameTF.clear();
            hotelCatagoryCB.setValue(null);
            cityNameTF.clear();
            contactNumberTF.clear();
            isAvailableCheckBox.setSelected(false);

        }
    }
}