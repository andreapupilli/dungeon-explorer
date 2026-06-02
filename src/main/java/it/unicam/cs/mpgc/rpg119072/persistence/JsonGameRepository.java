package it.unicam.cs.mpgc.rpg119072.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import it.unicam.cs.mpgc.rpg119072.model.GameState;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * JSON implementation of the GameRepository interface.
 * It stores the game state in a local JSON file.
 */
public class JsonGameRepository implements GameRepository {

    private static final Path DEFAULT_SAVE_PATH = Path.of("saves", "game-state.json");

    private final Gson gson;
    private final Path savePath;

    public JsonGameRepository() {
        this(DEFAULT_SAVE_PATH);
    }

    public JsonGameRepository(Path savePath) {
        if (savePath == null) {
            throw new IllegalArgumentException("Save path cannot be null.");
        }

        this.savePath = savePath;
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
    }

    @Override
    public void save(GameState gameState) throws IOException {
        if (gameState == null) {
            throw new IllegalArgumentException("Game state cannot be null.");
        }

        Path parent = savePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (Writer writer = Files.newBufferedWriter(savePath)) {
            gson.toJson(gameState, writer);
        }
    }

    @Override
    public GameState load() throws IOException {
        if (!saveExists()) {
            throw new IOException("No saved game found.");
        }

        try (Reader reader = Files.newBufferedReader(savePath)) {
            return gson.fromJson(reader, GameState.class);
        }
    }

    @Override
    public boolean saveExists() {
        return Files.exists(savePath);
    }
}