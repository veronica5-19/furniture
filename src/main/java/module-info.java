module com.example.furniture {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.furniture to javafx.fxml;
    exports com.example.furniture;
}