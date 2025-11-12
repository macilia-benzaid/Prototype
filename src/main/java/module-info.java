module firefighter {
  requires javafx.controls;
  requires javafx.fxml;
  requires javafx.graphics;
    requires firefighter;
    opens controller to javafx.fxml;
  exports app;
  opens app to javafx.fxml;
}
