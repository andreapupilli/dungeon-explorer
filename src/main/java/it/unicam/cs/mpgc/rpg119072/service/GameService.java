package it.unicam.cs.mpgc.rpg119072.service;

import it.unicam.cs.mpgc.rpg119072.model.Dungeon;
import it.unicam.cs.mpgc.rpg119072.model.ExplorationEvent;
import it.unicam.cs.mpgc.rpg119072.model.GameState;
import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.persistence.GameRepository;
import it.unicam.cs.mpgc.rpg119072.persistence.JsonGameRepository;

import java.io.IOException;
import java.util.List;

/**
 * Main application service.
 * It coordinates hero creation, dungeon exploration, random events,
 * game state updates and persistence.
 */
public class GameService {

    private final HeroFactory heroFactory;
    private final DungeonFactory dungeonFactory;
    private final BattleService battleService;
    private final ExplorationEventService explorationEventService;
    private final GameRepository gameRepository;

    private GameState currentGameState;

    public GameService() {
        this.heroFactory = new HeroFactory();
        this.dungeonFactory = new DungeonFactory();
        this.battleService = new BattleService();
        this.explorationEventService = new ExplorationEventService();
        this.gameRepository = new JsonGameRepository();
    }

    public GameState startNewGame(String heroName, HeroClassType heroClassType) {
        Hero hero = heroFactory.createHero(heroName, heroClassType);
        this.currentGameState = new GameState(hero);
        return currentGameState;
    }

    public List<Dungeon> getAvailableDungeons() {
        return dungeonFactory.createDefaultDungeons();
    }

    public String exploreDungeon(Dungeon dungeon) {
        ensureGameStarted();

        Hero hero = currentGameState.getHero();

        ExplorationEvent event = explorationEventService.generateRandomEvent();
        String eventLog = explorationEventService.applyEvent(hero, event);

        String resultLog;

        if (hero.isAlive()) {
            resultLog = eventLog + battleService.resolveBattle(hero, dungeon);
        } else {
            resultLog = eventLog + "The hero could not continue the exploration and has been defeated.\n";
        }

        currentGameState.setLastEventLog(resultLog);
        return resultLog;
    }

    public boolean useHealthPotion() {
        ensureGameStarted();

        boolean used = currentGameState.getHero()
                .getInventory()
                .useHealthPotion(currentGameState.getHero());

        if (used) {
            currentGameState.setLastEventLog("Health potion used.");
        } else {
            currentGameState.setLastEventLog("No health potion available.");
        }

        return used;
    }

    public void saveGame() throws IOException {
        ensureGameStarted();

        currentGameState.setLastEventLog("Game saved successfully.");
        gameRepository.save(currentGameState);
    }

    public GameState loadGame() throws IOException {
        this.currentGameState = gameRepository.load();
        return currentGameState;
    }

    public boolean saveExists() {
        return gameRepository.saveExists();
    }

    public GameState getCurrentGameState() {
        return currentGameState;
    }

    public void setCurrentGameState(GameState currentGameState) {
        if (currentGameState == null) {
            throw new IllegalArgumentException("Game state cannot be null.");
        }

        this.currentGameState = currentGameState;
    }

    public boolean hasActiveGame() {
        return currentGameState != null && currentGameState.hasHero();
    }

    private void ensureGameStarted() {
        if (!hasActiveGame()) {
            throw new IllegalStateException("No active game found.");
        }
    }
}