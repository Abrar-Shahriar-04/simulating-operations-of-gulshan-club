module com.example.imtiaz_2520903 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.imtiaz_2520903 to javafx.fxml;
    opens com.example.imtiaz_2520903.controller to javafx.fxml;

    exports com.example.imtiaz_2520903;
    exports com.example.imtiaz_2520903.controller;
    exports com.example.imtiaz_2520903.model;
    exports com.example.imtiaz_2520903.commonclass;
}
