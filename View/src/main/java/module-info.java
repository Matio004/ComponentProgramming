module View {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires ModelProject;
    opens org.openjfx to javafx.fxml;
    exports org.openjfx;
}