package it.unicam.cs.mpgc.rpg119072.service;

import it.unicam.cs.mpgc.rpg119072.model.ExplorationEvent;
import it.unicam.cs.mpgc.rpg119072.model.ExplorationEventType;
import it.unicam.cs.mpgc.rpg119072.model.Hero;

import java.util.List;
import java.util.Random;

/**
 * Service responsible for generating and applying random exploration events.
 * Events make dungeon exploration more dynamic before the battle starts.
 */
public class ExplorationEventService {

    private final Random random;

    public ExplorationEventService() {
        this.random = new Random();
    }

    public ExplorationEvent generateRandomEvent() {
        List<ExplorationEvent> events = List.of(
                new ExplorationEvent(
                        ExplorationEventType.HEALING_FOUNTAIN,
                        "The hero discovers a healing fountain and recovers health.",
                        20,
                        0,
                        0
                ),
                new ExplorationEvent(
                        ExplorationEventType.HIDDEN_TREASURE,
                        "The hero finds a hidden treasure chest containing gold.",
                        0,
                        20,
                        0
                ),
                new ExplorationEvent(
                        ExplorationEventType.TRAP,
                        "A hidden trap is triggered and damages the hero.",
                        -15,
                        0,
                        0
                ),
                new ExplorationEvent(
                        ExplorationEventType.ABANDONED_CAMP,
                        "The hero finds an abandoned camp and collects a health potion.",
                        0,
                        0,
                        1
                ),
                new ExplorationEvent(
                        ExplorationEventType.NOTHING,
                        "The dungeon corridor is silent. Nothing happens.",
                        0,
                        0,
                        0
                )
        );

        return events.get(random.nextInt(events.size()));
    }

    public String applyEvent(Hero hero, ExplorationEvent event) {
        if (hero == null) {
            throw new IllegalArgumentException("Hero cannot be null.");
        }
        if (event == null) {
            throw new IllegalArgumentException("Exploration event cannot be null.");
        }

        StringBuilder log = new StringBuilder();

        log.append("Event: ").append(formatEventName(event.getType())).append("\n");
        log.append(event.getDescription()).append("\n");

        if (event.getHealthChange() > 0) {
            hero.getStats().heal(event.getHealthChange());
            log.append("Health restored: +").append(event.getHealthChange()).append("\n");
        } else if (event.getHealthChange() < 0) {
            int healthBefore = hero.getStats().getCurrentHealth();
            hero.getStats().takeDamage(Math.abs(event.getHealthChange()));
            int actualDamage = healthBefore - hero.getStats().getCurrentHealth();

            log.append("Damage taken: ").append(actualDamage).append("\n");
        }

        if (event.getGoldChange() > 0) {
            hero.addGold(event.getGoldChange());
            log.append("Gold obtained: +").append(event.getGoldChange()).append("\n");
        }

        if (event.getPotionChange() > 0) {
            hero.getInventory().addHealthPotions(event.getPotionChange());
            log.append("Health potions obtained: +").append(event.getPotionChange()).append("\n");
        }

        log.append("\n");

        return log.toString();
    }

    private String formatEventName(ExplorationEventType type) {
        return switch (type) {
            case HEALING_FOUNTAIN -> "Healing Fountain";
            case HIDDEN_TREASURE -> "Hidden Treasure";
            case TRAP -> "Trap";
            case ABANDONED_CAMP -> "Abandoned Camp";
            case NOTHING -> "Silent Corridor";
        };
    }
}