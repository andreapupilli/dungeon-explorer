package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents a dungeon that the hero can explore.
 */
public class Dungeon {

    private String name;
    private String description;
    private int difficulty;
    private Enemy enemy;
    private Reward reward;

    public Dungeon() {
        // Required for JSON deserialization.
    }

    public Dungeon(String name, String description, int difficulty, Enemy enemy, Reward reward) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Dungeon name cannot be empty.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Dungeon description cannot be empty.");
        }
        if (difficulty <= 0) {
            throw new IllegalArgumentException("Difficulty must be greater than zero.");
        }
        if (enemy == null) {
            throw new IllegalArgumentException("Enemy cannot be null.");
        }
        if (reward == null) {
            throw new IllegalArgumentException("Reward cannot be null.");
        }

        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.enemy = enemy;
        this.reward = reward;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public Reward getReward() {
        return reward;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }

    public void setReward(Reward reward) {
        this.reward = reward;
    }

    @Override
    public String toString() {
        return name + " - Difficulty " + difficulty;
    }
}
