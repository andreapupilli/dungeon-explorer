package it.unicam.cs.mpgc.rpg119072.service;

import it.unicam.cs.mpgc.rpg119072.model.Dungeon;
import it.unicam.cs.mpgc.rpg119072.model.Enemy;
import it.unicam.cs.mpgc.rpg119072.model.Reward;
import it.unicam.cs.mpgc.rpg119072.model.Stats;

import java.util.List;

/**
 * Factory responsible for creating the available dungeons.
 * Each dungeon contains its own enemy and reward.
 */
public class DungeonFactory {

    public List<Dungeon> createDefaultDungeons() {
        return List.of(
                createGoblinCave(),
                createAncientCrypt(),
                createDarkForest()
        );
    }

    private Dungeon createGoblinCave() {
        Enemy enemy = new Enemy("Goblin Scout", new Stats(45, 10, 2));
        Reward reward = new Reward(30, 45, 1);

        return new Dungeon(
                "Goblin Cave",
                "A dark cave inhabited by goblin scouts.",
                1,
                enemy,
                reward
        );
    }

    private Dungeon createAncientCrypt() {
        Enemy enemy = new Enemy("Skeleton Guardian", new Stats(70, 14, 4));
        Reward reward = new Reward(55, 80, 1);

        return new Dungeon(
                "Ancient Crypt",
                "An abandoned crypt protected by undead guardians.",
                2,
                enemy,
                reward
        );
    }

    private Dungeon createDarkForest() {
        Enemy enemy = new Enemy("Orc Warrior", new Stats(95, 18, 5));
        Reward reward = new Reward(90, 120, 2);

        return new Dungeon(
                "Dark Forest",
                "A dangerous forest where hostile creatures attack travelers.",
                3,
                enemy,
                reward
        );
    }
}