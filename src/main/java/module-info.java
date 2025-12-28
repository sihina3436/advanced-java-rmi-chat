module org.example.advancedjavarmichat {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.advancedjavarmichat to javafx.fxml;
    exports org.example.advancedjavarmichat;
}