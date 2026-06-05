package it.unicam.cs.mpgc.rpg119072;

import it.unicam.cs.mpgc.rpg119072.model.GameState;
import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.model.Stats;
import it.unicam.cs.mpgc.rpg119072.persistence.JsonGameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class JsonGameRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    void saveAndLoadShouldPersistGameState() throws Exception {
        Path savePath = tempDir.resolve("game-state.json");

        JsonGameRepository repository = new JsonGameRepository(savePath);

        Hero hero = new Hero(
                "Lyra",
                HeroClassType.RANGER,
                new Stats(100, 19, 4)
        );

        GameState gameState = new GameState(hero);
        gameState.setLastEventLog("Test save.");

        repository.save(gameState);

        assertTrue(repository.saveExists());

        GameState loadedState = repository.load();

        assertNotNull(loadedState);
        assertNotNull(loadedState.getHero());
        assertEquals("Lyra", loadedState.getHero().getName());
        assertEquals(HeroClassType.RANGER, loadedState.getHero().getHeroClassType());
        assertEquals("Test save.", loadedState.getLastEventLog());
    }
}