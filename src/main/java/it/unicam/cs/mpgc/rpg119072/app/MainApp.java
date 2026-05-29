package it.unicam.cs.mpgc.rpg119072.app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("Dungeon Explorer");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label subtitle = new Label("Mini gioco di ruolo JavaFX - progetto MPGC");

        VBox root = new VBox(12, title, subtitle);
        root.setPadding(new Insets(24));

        Scene scene = new Scene(root, 640, 400);

        stage.setTitle("Dungeon Explorer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}