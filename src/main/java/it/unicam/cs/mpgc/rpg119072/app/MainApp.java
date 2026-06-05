package it.unicam.cs.mpgc.rpg119072.app;

import it.unicam.cs.mpgc.rpg119072.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        GameView gameView = new GameView();

        Scene scene = new Scene(gameView.createContent(), 900, 600);

        stage.setTitle("Dungeon Explorer");
        stage.setScene(scene);
        stage.setMinWidth(850);
        stage.setMinHeight(550);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}