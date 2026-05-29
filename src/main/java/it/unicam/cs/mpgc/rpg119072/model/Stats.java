package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents the main statistics of a character.
 * It is used by both heroes and enemies.
 */
public class Stats {

    private int maxHealth;
    private int currentHealth;
    private int attack;
    private int defense;

    public Stats() {
        // Required for JSON deserialization.
    }

    public Stats(int maxHealth, int attack, int defense) {
        if (maxHealth <= 0) {
            throw new IllegalArgumentException("Max health must be greater than zero.");
        }
        if (attack < 0 || defense < 0) {
            throw new IllegalArgumentException("Attack and defense cannot be negative.");
        }

        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.attack = attack;
        this.defense = defense;
    }

    public void takeDamage(int rawDamage) {
        int actualDamage = Math.max(1, rawDamage - defense);
        currentHealth = Math.max(0, currentHealth - actualDamage);
    }

    public void heal(int amount) {
        if (amount <= 0) {
            return;
        }
        currentHealth = Math.min(maxHealth, currentHealth + amount);
    }

    public boolean isAlive() {
        return currentHealth > 0;
    }

    public void increaseMaxHealth(int amount) {
        if (amount > 0) {
            maxHealth += amount;
            currentHealth += amount;
        }
    }

    public void increaseAttack(int amount) {
        if (amount > 0) {
            attack += amount;
        }
    }

    public void increaseDefense(int amount) {
        if (amount > 0) {
            defense += amount;
        }
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }
}