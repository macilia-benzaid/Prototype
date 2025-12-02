package app;

import controller.Controller;
import controller.MenuController;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SimulatorApplication extends javafx.application.Application {

    private static final String MENU_RESOURCE_PATH = "/view/menu.fxml";
    private static final String VIEW_RESOURCE_PATH = "/view/view.fxml";
    private static final String VIRUS_VIEW_PATH = "/view/virus_view.fxml";
    private static final String PFC_VIEW_PATH = "/view/PFC_view.fxml";

    private static final String APP_NAME = "Simulation Menu";

    private static final int ROW_COUNT = 20;
    private static final int COLUMN_COUNT = 20;
    private static final int BOX_WIDTH = 50;
    private static final int BOX_HEIGHT = 50;

    public static final int INITIAL_FIRE_COUNT = 4;
    public static final int INITIAL_FIREFIGHTER_COUNT = 1;
    public static final int INITIAL_CLOUD_COUNT = 3;
    public static final int INITIAL_MOTORIZED_FIREFIGHTER_COUNT = 2;
    public static final int INITIAL_MONTAIN_COUNT = 20;
    public static final int INITIAL_ROAD_COUNT = 10;
    public static final int INITIAL_ROCK_COUNT = 10;

    private Stage primaryStage;
    private Parent view;

    private void initializePrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle(APP_NAME);
        this.primaryStage.setOnCloseRequest(event -> Platform.exit());
        this.primaryStage.setResizable(true);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        initializePrimaryStage(primaryStage);
        initializeMenuView();
        showScene();
    }

    /**
     * Menu
     */
    private void initializeMenuView() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        URL location = SimulatorApplication.class.getResource(MENU_RESOURCE_PATH);
        loader.setLocation(location);
        view = loader.load();

        MenuController menuController = loader.getController();
        menuController.setApplication(this);
    }

    /**
     * Firefighter Simulation
     */
    public void loadFirefighterGame() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        URL location = SimulatorApplication.class.getResource(VIEW_RESOURCE_PATH);
        loader.setLocation(location);
        view = loader.load();

        Controller controller = loader.getController();
        controller.setApplication(this);
        controller.initialize(
                BOX_WIDTH,
                BOX_HEIGHT,
                COLUMN_COUNT,
                ROW_COUNT,
                INITIAL_FIRE_COUNT,
                INITIAL_FIREFIGHTER_COUNT,
                INITIAL_MOTORIZED_FIREFIGHTER_COUNT,
                INITIAL_CLOUD_COUNT,
                INITIAL_MONTAIN_COUNT,
                INITIAL_ROAD_COUNT,
                INITIAL_ROCK_COUNT
        );

        showScene();
    }

    /**
     * Virus Simulation
     */
    public void loadVirusGame() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        URL location = SimulatorApplication.class.getResource("/view/virus_view.fxml");
        loader.setLocation(location);
        view = loader.load();

        controller.VirusController virusController = loader.getController();
        virusController.setApplication(this);

        showScene();
    }

    /**
     * PFC Simulation
     */
    public void loadPFCGame() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        URL location = SimulatorApplication.class.getResource("/view/pfc_view.fxml");
        loader.setLocation(location);
        view = loader.load();

        controller.PFCController PFCController = loader.getController();
        PFCController.setApplication(this);

        showScene();
    }


    public void loadMenuView() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        URL location = SimulatorApplication.class.getResource("/view/menu.fxml");
        loader.setLocation(location);
        view = loader.load();


        controller.MenuController menuController = loader.getController();
        menuController.setApplication(this);

        showScene();
    }


    private void showScene() {
        Scene scene = new Scene(view);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}