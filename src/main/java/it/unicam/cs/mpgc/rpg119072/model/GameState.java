package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents the current state of the game.
 * This object will be saved and loaded through the persistence layer.
 */
public class GameState {

    private Hero hero;
    private String lastEventLog;

    public GameState() {
        // Required for JSON deserialization.
    }

    public GameState(Hero hero) {
        if (hero == null) {
            throw new IllegalArgumentException("Hero cannot be null.");
        }

        this.hero = hero;
        this.lastEventLog = "New adventure started.";
    }

    public boolean hasHero() {
        return hero != null;
    }

    public Hero getHero() {
        return hero;
    }

    public String getLastEventLog() {
        return lastEventLog;
    }

    public void setHero(Hero hero) {
        this.hero = hero;
    }

    public void setLastEventLog(String lastEventLog) {
        this.lastEventLog = lastEventLog;
    }
}