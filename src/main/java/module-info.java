module org.example.la6gui {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.la6gui to javafx.fxml;
    exports org.example.la6gui;
}