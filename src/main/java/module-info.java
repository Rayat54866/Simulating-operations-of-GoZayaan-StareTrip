module com.example.demo54 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;

    opens com.example.demo54 to javafx.fxml;
    exports com.example.demo54;
    exports com.example.demo54.Rayat.User3;
    opens com.example.demo54.Rayat.User3 to javafx.fxml;
    exports com.example.demo54.Rayat.User4;
    opens com.example.demo54.Rayat.User4 to javafx.fxml;
}