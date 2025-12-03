package controller;

import app.SimulatorApplication;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import model.PFC.PFCBoard;
import model.PFC.PFCElement;
import view.PFCGrid;

public class PFCController {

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

    private PFCBoard board;
    private PFCGrid grid;

    private Timeline timeline;

    private SimulatorApplication app;

    public void setApplication(SimulatorApplication app) {
        this.app = app;
    }

    @FXML
    public void initialize() {
        // initialisation
        board = new PFCBoard(20, 20, 40, 40, 40);

        // Grille graphique
        grid = new PFCGrid();
        grid.setDimensions(board.columnCount(), board.rowCount(), 30, 30);
        rootPane.getChildren().add(grid);

        // Refresh initial
        redraw();

        timeline = new Timeline(new KeyFrame(Duration.millis(300), e -> nextStep()));
        timeline.setCycleCount(Timeline.INDEFINITE);

        // Boutons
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

        PFCElement winner = board.checkWinner();
        if (winner != PFCElement.EMPTY) {
            System.out.println("Gagnant : " + winner);

            // un popup sur l'ecrant
            javafx.scene.control.Alert alert =
                    new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText("Le gagnant est : " + winner);
            alert.show();

            timeline.pause();
            return;
        }

        redraw();
    }

    private void reset() {
        timeline.pause();
        board = new PFCBoard(20, 20, 40, 40, 40);
        redraw();
    }

    private void redraw() {
        PFCElement[][] snapshot = new PFCElement[board.rowCount()][board.columnCount()];
        for (int r = 0; r < board.rowCount(); r++) {
            for (int c = 0; c < board.columnCount(); c++) {
                snapshot[r][c] = board.getElementAt(new util.Position(r, c));
            }
        }
        grid.repaint(snapshot);
    }
}
