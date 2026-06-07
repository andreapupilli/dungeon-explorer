package it.unicam.cs.mpgc.rpg119072.app;

import it.unicam.cs.mpgc.rpg119072.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        GameView gameView = new GameView();

        Scene scene = new Scene(gameView.createContent(), 950, 620);
        loadStylesheet(scene);

        stage.setTitle("Dungeon Explorer");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(580);
        stage.show();
    }

    private void loadStylesheet(Scene scene) {
        URL stylesheetUrl = getClass().getResource("/style.css");

        if (stylesheetUrl != null) {
            scene.getStylesheets().add(stylesheetUrl.toExternalForm());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}