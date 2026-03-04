module com.example.eventhandling_sec001dc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.eventhandling_sec001dc to javafx.fxml;
    exports com.example.eventhandling_sec001dc;
}