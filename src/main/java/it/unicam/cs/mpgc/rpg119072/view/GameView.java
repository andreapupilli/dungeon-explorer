package it.unicam.cs.mpgc.rpg119072.view;

import it.unicam.cs.mpgc.rpg119072.model.Dungeon;
import it.unicam.cs.mpgc.rpg119072.model.GameState;
import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.service.GameService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;

/**
 * Main JavaFX view of the application.
 * It allows the player to create a hero, explore dungeons, use potions,
 * save the game and load a previous game state.
 */
public class GameView {

    private final GameService gameService;

    private final TextField heroNameField;
    private final ComboBox<HeroClassType> heroClassComboBox;
    private final ComboBox<Dungeon> dungeonComboBox;

    private final Label heroInfoLabel;
    private final Label statsLabel;
    private final TextArea logArea;

    private final Button createHeroButton;
    private final Button exploreDungeonButton;
    private final Button usePotionButton;
    private final Button saveButton;
    private final Button loadButton;

    public GameView() {
        this.gameService = new GameService();

        this.heroNameField = new TextField();
        this.heroClassComboBox = new ComboBox<>();
        this.dungeonComboBox = new ComboBox<>();

        this.heroInfoLabel = new Label("No hero created.");
        this.statsLabel = new Label("Create or load a hero to start.");
        this.logArea = new TextArea();

        this.createHeroButton = new Button("Create Hero");
        this.exploreDungeonButton = new Button("Explore Dungeon");
        this.usePotionButton = new Button("Use Potion");
        this.saveButton = new Button("Save Game");
        this.loadButton = new Button("Load Game");
    }

    public Parent createContent() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(16));

        Label title = new Label("Dungeon Explorer");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label subtitle = new Label("Create a hero, explore dungeons and survive the adventure.");

        VBox topBox = new VBox(4, title, subtitle);
        topBox.setPadding(new Insets(0, 0, 16, 0));

        root.setTop(topBox);
        root.setLeft(createControlPanel());
        root.setCenter(createLogPanel());

        initializeControls();
        updateGameInfo();

        return root;
    }

    private VBox createControlPanel() {
        VBox panel = new VBox(14);
        panel.setPadding(new Insets(0, 16, 0, 0));
        panel.setPrefWidth(320);

        Label creationTitle = new Label("Hero Creation");
        creationTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        heroNameField.setPromptText("Hero name");

        heroClassComboBox.setItems(FXCollections.observableArrayList(HeroClassType.values()));
        heroClassComboBox.setValue(HeroClassType.WARRIOR);

        GridPane creationGrid = new GridPane();
        creationGrid.setHgap(8);
        creationGrid.setVgap(8);

        creationGrid.add(new Label("Name:"), 0, 0);
        creationGrid.add(heroNameField, 1, 0);
        creationGrid.add(new Label("Class:"), 0, 1);
        creationGrid.add(heroClassComboBox, 1, 1);

        Label dungeonTitle = new Label("Dungeon Exploration");
        dungeonTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        List<Dungeon> dungeons = gameService.getAvailableDungeons();
        dungeonComboBox.setItems(FXCollections.observableArrayList(dungeons));
        if (!dungeons.isEmpty()) {
            dungeonComboBox.setValue(dungeons.get(0));
        }

        HBox gameButtons = new HBox(8, usePotionButton, saveButton, loadButton);

        Label heroTitle = new Label("Current Hero");
        heroTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        panel.getChildren().addAll(
                creationTitle,
                creationGrid,
                createHeroButton,
                new Separator(),
                dungeonTitle,
                dungeonComboBox,
                exploreDungeonButton,
                new Separator(),
                gameButtons,
                new Separator(),
                heroTitle,
                heroInfoLabel,
                statsLabel
        );

        return panel;
    }

    private VBox createLogPanel() {
        VBox panel = new VBox(8);

        Label logTitle = new Label("Adventure Log");
        logTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPrefHeight(500);

        panel.getChildren().addAll(logTitle, logArea);
        return panel;
    }

    private void initializeControls() {
        createHeroButton.setOnAction(event -> createHero());
        exploreDungeonButton.setOnAction(event -> exploreSelectedDungeon());
        usePotionButton.setOnAction(event -> usePotion());
        saveButton.setOnAction(event -> saveGame());
        loadButton.setOnAction(event -> loadGame());
    }

    private void createHero() {
        String heroName = heroNameField.getText();

        if (heroName == null || heroName.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Invalid hero name", "Please enter a hero name.");
            return;
        }

        HeroClassType selectedClass = heroClassComboBox.getValue();
        gameService.startNewGame(heroName.trim(), selectedClass);

        logArea.setText("New hero created: " + heroName.trim() + " (" + selectedClass + ").");
        updateGameInfo();
    }

    private void exploreSelectedDungeon() {
        if (!gameService.hasActiveGame()) {
            showAlert(Alert.AlertType.WARNING, "No active game", "Create or load a hero before exploring a dungeon.");
            return;
        }

        Dungeon selectedDungeon = dungeonComboBox.getValue();

        if (selectedDungeon == null) {
            showAlert(Alert.AlertType.WARNING, "No dungeon selected", "Please select a dungeon.");
            return;
        }

        String log = gameService.exploreDungeon(selectedDungeon);
        logArea.setText(log);
        updateGameInfo();
        refreshDungeons();
    }

    private void usePotion() {
        if (!gameService.hasActiveGame()) {
            showAlert(Alert.AlertType.WARNING, "No active game", "Create or load a hero before using a potion.");
            return;
        }

        boolean used = gameService.useHealthPotion();

        if (used) {
            logArea.setText("Health potion used successfully.");
        } else {
            logArea.setText("No health potion available.");
        }

        updateGameInfo();
    }

    private void saveGame() {
        if (!gameService.hasActiveGame()) {
            showAlert(Alert.AlertType.WARNING, "No active game", "Create or load a hero before saving.");
            return;
        }

        try {
            gameService.saveGame();
            logArea.setText("Game saved successfully.");
            updateGameInfo();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Save error", "Unable to save the game: " + e.getMessage());
        }
    }

    private void loadGame() {
        try {
            GameState loadedState = gameService.loadGame();

            if (loadedState == null || !loadedState.hasHero()) {
                showAlert(Alert.AlertType.ERROR, "Load error", "Saved game is not valid.");
                return;
            }

            logArea.setText("Game loaded successfully.");
            updateGameInfo();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Load error", "Unable to load the game: " + e.getMessage());
        }
    }

    private void updateGameInfo() {
        if (!gameService.hasActiveGame()) {
            heroInfoLabel.setText("No hero created.");
            statsLabel.setText("Create or load a hero to start.");
            return;
        }

        Hero hero = gameService.getCurrentGameState().getHero();

        heroInfoLabel.setText(
                "Name: " + hero.getName()
                        + "\nClass: " + hero.getHeroClassType()
                        + "\nLevel: " + hero.getLevel()
                        + "\nExperience: " + hero.getExperience()
                        + "\nGold: " + hero.getGold()
        );

        statsLabel.setText(
                "HP: " + hero.getStats().getCurrentHealth() + "/" + hero.getStats().getMaxHealth()
                        + "\nAttack: " + hero.getStats().getAttack()
                        + "\nDefense: " + hero.getStats().getDefense()
                        + "\nPotions: " + hero.getInventory().getHealthPotions()
        );
    }

    private void refreshDungeons() {
        List<Dungeon> dungeons = gameService.getAvailableDungeons();
        dungeonComboBox.setItems(FXCollections.observableArrayList(dungeons));

        if (!dungeons.isEmpty()) {
            dungeonComboBox.setValue(dungeons.get(0));
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}