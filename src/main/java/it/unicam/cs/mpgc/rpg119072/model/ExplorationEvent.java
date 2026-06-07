package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents an event that can occur before a dungeon battle.
 * An event has a type, a description and optional effects on the hero.
 */
public class ExplorationEvent {

    private ExplorationEventType type;
    private String description;
    private int healthChange;
    private int goldChange;
    private int potionChange;

    public ExplorationEvent() {
        // Required for JSON deserialization.
    }

    public ExplorationEvent(ExplorationEventType type, String description, int healthChange, int goldChange, int potionChange) {
        if (type == null) {
            throw new IllegalArgumentException("Event type cannot be null.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Event description cannot be empty.");
        }

        this.type = type;
        this.description = description;
        this.healthChange = healthChange;
        this.goldChange = goldChange;
        this.potionChange = potionChange;
    }

    public ExplorationEventType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public int getHealthChange() {
        return healthChange;
    }

    public int getGoldChange() {
        return goldChange;
    }

    public int getPotionChange() {
        return potionChange;
    }

    public void setType(ExplorationEventType type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setHealthChange(int healthChange) {
        this.healthChange = healthChange;
    }

    public void setGoldChange(int goldChange) {
        this.goldChange = goldChange;
    }

    public void setPotionChange(int potionChange) {
        this.potionChange = potionChange;
    }
}