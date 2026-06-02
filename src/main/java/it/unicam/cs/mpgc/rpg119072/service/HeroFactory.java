package it.unicam.cs.mpgc.rpg119072.service;

import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.model.Stats;

/**
 * Factory responsible for creating heroes with predefined statistics.
 * This class centralizes hero creation and makes it easier to add new hero classes.
 */
public class HeroFactory {

    public Hero createHero(String name, HeroClassType heroClassType) {
        if (heroClassType == null) {
            throw new IllegalArgumentException("Hero class cannot be null.");
        }

        Stats stats = switch (heroClassType) {
            case WARRIOR -> new Stats(120, 16, 6);
            case MAGE -> new Stats(80, 24, 2);
            case RANGER -> new Stats(100, 19, 4);
        };

        return new Hero(name, heroClassType, stats);
    }
}