package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents the player's inventory.
 * For the first release, the inventory manages only health potions.
 */
public class Inventory {

    private int healthPotions;

    public Inventory() {
        this.healthPotions = 0;
    }

    public Inventory(int healthPotions) {
        if (healthPotions < 0) {
            throw new IllegalArgumentException("Health potions cannot be negative.");
        }
        this.healthPotions = healthPotions;
    }

    public boolean hasHealthPotion() {
        return healthPotions > 0;
    }

    public void addHealthPotions(int amount) {
        if (amount > 0) {
            healthPotions += amount;
        }
    }

    public boolean useHealthPotion(Hero hero) {
        if (!hasHealthPotion() || hero == null) {
            return false;
        }

        healthPotions--;
        hero.getStats().heal(25);
        return true;
    }

    public int getHealthPotions() {
        return healthPotions;
    }

    public void setHealthPotions(int healthPotions) {
        this.healthPotions = healthPotions;
    }
}