package controller;

import app.SimulatorApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import model.virus.VirusBoard;
import model.virus.VirusElement;

import model.virus.population.*;
import model.virus.infection.*;
import model.virus.doctor.*;

import util.Position;
import view.VirusGrid;

public class VirusController {

  @FXML
  private StackPane rootPane;

  @FXML
  private Button menuBtn;

  @FXML
  private Button playBtn;

  @FXML
  private Button pauseBtn;

  @FXML
  private Button nextBtn;

  @FXML
  private Button resetBtn;

  private VirusBoard board;
  private VirusGrid grid;

  private Timeline timeline;

  private SimulatorApplication app;

  public void setApplication(SimulatorApplication app) {
    this.app = app;
  }

  @FXML
  public void initialize() {

    // ------------------------------------------------------------
    // 1) Create STRATEGIES + RULES
    // ------------------------------------------------------------

    // Population strategies
    PopulationMovementStrategy movement = new RandomMovementStrategy();
    CollisionStrategy collision = new PopulationCollisionStrategy();

    // Infection rules
    InfectionSpreadRule spread = new InfectionSpread(0.30);
    InfectionProgressionRule progression = new InfectionProgression(7);
    DeadCleanupRule cleanup = new DeadCleanup();

    // Doctor rules & strategies
    MovementStrategy doctorMove = new StepStrategy();
    TargetingStrategy doctorTarget = new NearestInfected();

    DoctorInfectionRule doctorInfection = new SurroundInfection(2);
    DoctorHealingRule doctorHealing = new Healing();
    DoctorRespawnRule doctorRespawn = new Respawn(2, 2);

    // ------------------------------------------------------------
    // 2) Create MANAGERS (WITHOUT BOARD)
    // ------------------------------------------------------------

    PopulationManager populationManager = new PopulationManager(movement, collision);
    InfectionManager infectionManager = new InfectionManager(spread, progression, cleanup);
    DoctorManager doctorManager = new DoctorManager(
      doctorMove,
      doctorTarget,
      doctorInfection,
      doctorHealing,
      doctorRespawn
    );

    // ------------------------------------------------------------
    // 3) Create BOARD and inject managers
    // ------------------------------------------------------------

    board = new VirusBoard(
      20,
      20,
      populationManager,
      infectionManager,
      doctorManager
    );

    // The board constructor automatically calls:
    // populationManager.bindBoard(this)
    // infectionManager.bindBoard(this)
    // doctorManager.bindBoard(this)

    // ------------------------------------------------------------
    // 4) Grid visual setup
    // ------------------------------------------------------------

    grid = new VirusGrid();
    grid.setDimensions(board.columnCount(), board.rowCount(), 30, 30);
    rootPane.getChildren().add(grid);

    redraw();

    // ------------------------------------------------------------
    // 5) Timeline setup
    // ------------------------------------------------------------

    timeline = new Timeline(new KeyFrame(Duration.millis(300), e -> nextStep()));
    timeline.setCycleCount(Timeline.INDEFINITE);

    // ------------------------------------------------------------
    // 6) Button actions
    // ------------------------------------------------------------

    playBtn.setOnAction(e -> play());
    pauseBtn.setOnAction(e -> pause());
    nextBtn.setOnAction(e -> nextStep());
    resetBtn.setOnAction(e -> reset());

    menuBtn.setOnAction(e -> {
      try {
        app.loadMenuView();
      } catch (Exception ex) {
        ex.printStackTrace();
      }
    });
  }

  private void play() { timeline.play(); }

  private void pause() { timeline.pause(); }

  private void nextStep() {
    board.updateToNextGeneration();
    redraw();
  }

  private void reset() {
    timeline.pause();
    board.reset();
    redraw();
  }

  private void redraw() {
    VirusElement[][] snapshot = board.getSnapshot();
    grid.repaint(snapshot);
  }
}
