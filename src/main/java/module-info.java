module firefighter {
  requires javafx.controls;
  requires javafx.fxml;
  requires javafx.graphics;
    requires java.desktop;
    requires firefighter;
    opens controller to javafx.fxml;
  exports app;
  opens app to javafx.fxml;
}
