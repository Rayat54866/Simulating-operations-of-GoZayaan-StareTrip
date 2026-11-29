module com.example.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.project to javafx.fxml;
    exports com.example.project;
    exports com.example.project.maisha;
    opens com.example.project.maisha to javafx.fxml;
}