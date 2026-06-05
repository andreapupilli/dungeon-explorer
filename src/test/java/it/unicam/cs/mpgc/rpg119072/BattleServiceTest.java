package it.unicam.cs.mpgc.rpg119072;

import it.unicam.cs.mpgc.rpg119072.model.Dungeon;
import it.unicam.cs.mpgc.rpg119072.model.Enemy;
import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.model.Reward;
import it.unicam.cs.mpgc.rpg119072.model.Stats;
import it.unicam.cs.mpgc.rpg119072.service.BattleService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BattleServiceTest {

    @Test
    void resolveBattleShouldRewardHeroWhenEnemyIsDefeated() {
        Hero hero = new Hero(
                "Eldon",
                HeroClassType.WARRIOR,
                new Stats(200, 50, 10)
        );

        Enemy enemy = new Enemy(
                "Weak Goblin",
                new Stats(20, 1, 0)
        );

        Reward reward = new Reward(25, 40, 1);

        Dungeon dungeon = new Dungeon(
                "Test Cave",
                "A simple test dungeon.",
                1,
                enemy,
                reward
        );

        BattleService battleService = new BattleService();

        String log = battleService.resolveBattle(hero, dungeon);

        assertTrue(hero.isAlive());
        assertEquals(25, hero.getGold());
        assertEquals(40, hero.getExperience());
        assertEquals(3, hero.getInventory().getHealthPotions());
        assertTrue(log.contains("Dungeon completed successfully"));
    }
}