module azerty {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    opens com.project to javafx.fxml;
    exports com.project;

    opens com.project.controller to javafx.fxml;
    exports com.project.controller;
}