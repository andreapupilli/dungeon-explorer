package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents the reward obtained after completing a dungeon.
 */
public class Reward {

    private int gold;
    private int experience;
    private int healthPotions;

    public Reward() {
        // Required for JSON deserialization.
    }

    public Reward(int gold, int experience, int healthPotions) {
        if (gold < 0 || experience < 0 || healthPotions < 0) {
            throw new IllegalArgumentException("Reward values cannot be negative.");
        }

        this.gold = gold;
        this.experience = experience;
        this.healthPotions = healthPotions;
    }

    public int getGold() {
        return gold;
    }

    public int getExperience() {
        return experience;
    }

    public int getHealthPotions() {
        return healthPotions;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setHealthPotions(int healthPotions) {
        this.healthPotions = healthPotions;
    }
}
