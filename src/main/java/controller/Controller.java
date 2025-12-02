package controller;

import app.SimulatorApplication;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.util.Duration;
import javafx.util.Pair;
import model.firefighter.Board;
import model.firefighter.FirefighterBoard;
import model.firefighter.ModelElement;
import model.firefighter.TerrainType;
import util.Position;
import view.Grid;
import view.ViewElement;

import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.requireNonNull;

public class Controller {

  public static final int PERIOD_IN_MILLISECONDS = 50;

  // Reference to application
  private SimulatorApplication app;

  public void setApplication(SimulatorApplication app) {
    this.app = app;
  }

  @FXML
  private Button menuButton;

  @FXML
  public Button restartButton;
  @FXML
  public Button oneStepButton;
  @FXML
  public Label generationNumberLabel;
  @FXML
  private ToggleButton pauseToggleButton;
  @FXML
  private ToggleButton playToggleButton;
  @FXML
  private Grid<ViewElement> grid;

  private Timeline timeline;
  private Board<List<ModelElement>> board;

  @FXML
  private void initialize() {
    initializePlayAndPauseToggleButtons();
    initializeTimeline();
  }

  private void initializePlayAndPauseToggleButtons() {
    ToggleGroup toggleGroup = new PersistentToggleGroup();
    toggleGroup.getToggles().addAll(playToggleButton, pauseToggleButton);
    pauseToggleButton.setSelected(true);
  }

  private void setModel(FirefighterBoard firefighterBoard) {
    this.board = requireNonNull(firefighterBoard, "firefighter.model is null");
  }

  private void updateBoard() {
    List<Position> updatedPositions = board.updateToNextGeneration();
    List<Pair<Position, ViewElement>> updatedSquares = new ArrayList<>();
    for (Position updatedPosition : updatedPositions) {
      List<ModelElement> squareState = board.getState(updatedPosition);
      ViewElement viewElement = getViewElement(squareState, updatedPosition);
      updatedSquares.add(new Pair<>(updatedPosition, viewElement));
    }
    grid.repaint(updatedSquares);
    updateGenerationLabel(board.stepNumber());
  }

  private void repaintGrid() {
    int columnCount = board.columnCount();
    int rowCount = board.rowCount();
    ViewElement[][] viewElements = new ViewElement[rowCount][columnCount];
    for (int column = 0; column < columnCount; column++) {
      for (int row = 0; row < rowCount; row++) {
        Position pos = new Position(row, column);
        viewElements[row][column] = getViewElement(board.getState(pos), pos);
      }
    }
    grid.repaint(viewElements);
    updateGenerationLabel(board.stepNumber());
  }

  private ViewElement getViewElement(List<ModelElement> squareState, Position pos) {
    if (squareState.contains(ModelElement.FIREFIGHTER)) {
      return ViewElement.FIREFIGHTER;
    }
    if (squareState.contains(ModelElement.FIRE)) {
      return ViewElement.FIRE;
    }
    if (squareState.contains(ModelElement.CLOUD)) {
      return ViewElement.CLOUD;
    }
    if (squareState.contains(ModelElement.MOTORIZEDFIREFIGHTER)) {
      return ViewElement.MOTORIZEDFIREFIGHTER;
    }

    TerrainType terrain = ((FirefighterBoard) board).getTerrain(pos);

    return switch (terrain) {
      case MOUNTAIN -> ViewElement.MOUNTAIN;
      case ROAD -> ViewElement.ROAD;
      case ROCK -> ViewElement.ROCK;
      case NORMAL -> ViewElement.NORMAL;
    };
  }

  private void initializeTimeline() {
    Duration duration = new Duration(Controller.PERIOD_IN_MILLISECONDS);
    EventHandler<ActionEvent> eventHandler = event -> updateBoard();
    KeyFrame keyFrame = new KeyFrame(duration, eventHandler);
    timeline = new Timeline(keyFrame);
    timeline.setCycleCount(Animation.INDEFINITE);
  }

  public void play() {
    timeline.play();
  }

  public void pause() {
    timeline.pause();
  }

  public void pauseToggleButtonAction() {
    this.pause();
  }

  public void playToggleButtonAction() {
    this.play();
  }

  public void restartButtonAction() {
    this.pause();
    board.reset();
    pauseToggleButton.setSelected(true);
    repaintGrid();
  }

  public void initialize(int squareWidth, int squareHeight, int columnCount,
    int rowCount, int initialFireCount, int initialFirefighterCount,
    int initialMotorizedCount, int initialCloudCount,
    int initialMountainCount, int initialRoadCount, int initialRockCount) {

    grid.setDimensions(columnCount, rowCount, squareWidth, squareHeight);
    this.setModel(new FirefighterBoard(columnCount, rowCount,
      initialFireCount, initialFirefighterCount,
      initialMountainCount, initialRoadCount, initialRockCount));

    repaintGrid();
  }

  public void oneStepButtonAction() {
    this.pause();
    updateBoard();
  }

  private void updateGenerationLabel(int value) {
    generationNumberLabel.setText(Integer.toString(value));
  }

  // Revenir au menu
  public void menuButtonAction() {
    try {
      app.loadMenuView();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
