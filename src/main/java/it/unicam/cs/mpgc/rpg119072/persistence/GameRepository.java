package it.unicam.cs.mpgc.rpg119072.persistence;

import it.unicam.cs.mpgc.rpg119072.model.GameState;

import java.io.IOException;

/**
 * Repository abstraction for saving and loading the game state.
 * This interface allows the persistence mechanism to be replaced in the future.
 */
public interface GameRepository {

    void save(GameState gameState) throws IOException;

    GameState load() throws IOException;

    boolean saveExists();
}