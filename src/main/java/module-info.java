module org.example.projectwork {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens org.example.projectwork to javafx.fxml;
    exports org.example.projectwork;
}