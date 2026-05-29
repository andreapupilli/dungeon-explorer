package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents an enemy found inside a dungeon.
 */
public class Enemy {

    private String name;
    private Stats stats;

    public Enemy() {
        // Required for JSON deserialization.
    }

    public Enemy(String name, Stats stats) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Enemy name cannot be empty.");
        }
        if (stats == null) {
            throw new IllegalArgumentException("Stats cannot be null.");
        }

        this.name = name;
        this.stats = stats;
    }

    public boolean isAlive() {
        return stats != null && stats.isAlive();
    }

    public String getName() {
        return name;
    }

    public Stats getStats() {
        return stats;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStats(Stats stats) {
        this.stats = stats;
    }
}