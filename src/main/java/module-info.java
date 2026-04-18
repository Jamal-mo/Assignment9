module org.example.assignment9 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.assignment9 to javafx.fxml;
    exports org.example.assignment9;
    exports org.example.assignment9.Factories;
    opens org.example.assignment9.Factories to javafx.fxml;
}