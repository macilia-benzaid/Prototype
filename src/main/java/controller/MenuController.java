package controller;

import app.SimulatorApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {

  private SimulatorApplication app;

  @FXML
  private Button firefighterBtn;

  @FXML
  private Button virusBtn;

  public void setApplication(SimulatorApplication app) {
    this.app = app;
  }

  @FXML
  public void initialize() {

    firefighterBtn.setOnAction(e -> {
      try {
        app.loadFirefighterGame();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });

    virusBtn.setOnAction(e -> {
      try {
        app.loadVirusGame();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });
  }
}
