module com.example.practice {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens com.example.practice to javafx.fxml;
    exports com.example.practice;
}