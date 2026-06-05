package it.unicam.cs.mpgc.rpg119072.service;

import it.unicam.cs.mpgc.rpg119072.model.Dungeon;
import it.unicam.cs.mpgc.rpg119072.model.Enemy;
import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.Stats;

import java.util.Random;

/**
 * Service responsible for resolving battles between the hero and dungeon enemies.
 * The battle is automatic and produces a textual log.
 */
public class BattleService {

    private static final int MAX_TURNS = 30;

    private final Random random;

    public BattleService() {
        this.random = new Random();
    }

    public String resolveBattle(Hero hero, Dungeon dungeon) {
        if (hero == null) {
            throw new IllegalArgumentException("Hero cannot be null.");
        }
        if (dungeon == null) {
            throw new IllegalArgumentException("Dungeon cannot be null.");
        }

        Enemy enemy = new Enemy(
                dungeon.getEnemy().getName(),
                new Stats(
                        dungeon.getEnemy().getStats().getMaxHealth(),
                        dungeon.getEnemy().getStats().getAttack(),
                        dungeon.getEnemy().getStats().getDefense()
                )
        );
        StringBuilder log = new StringBuilder();

        log.append("Exploration started: ").append(dungeon.getName()).append("\n");
        log.append(dungeon.getDescription()).append("\n\n");
        log.append("Enemy encountered: ").append(enemy.getName()).append("\n\n");

        int turn = 1;

        while (hero.isAlive() && enemy.isAlive() && turn <= MAX_TURNS) {
            log.append("Turn ").append(turn).append("\n");

            int heroDamage = generateDamage(hero.getStats().getAttack());
            int actualHeroDamage = calculateActualDamage(heroDamage, enemy.getStats().getDefense());
            enemy.getStats().takeDamage(heroDamage);

            log.append(hero.getName())
                    .append(" attacks and deals ")
                    .append(actualHeroDamage)
                    .append(" damage.\n");

            if (!enemy.isAlive()) {
                log.append(enemy.getName()).append(" has been defeated.\n");
                break;
            }

            int enemyDamage = generateDamage(enemy.getStats().getAttack());
            int actualEnemyDamage = calculateActualDamage(enemyDamage, hero.getStats().getDefense());
            hero.getStats().takeDamage(enemyDamage);

            log.append(enemy.getName())
                    .append(" attacks and deals ")
                    .append(actualEnemyDamage)
                    .append(" damage.\n");

            log.append("Hero HP: ")
                    .append(hero.getStats().getCurrentHealth())
                    .append("/")
                    .append(hero.getStats().getMaxHealth())
                    .append("\n\n");

            turn++;
        }

        if (hero.isAlive() && !enemy.isAlive()) {
            hero.gainReward(dungeon.getReward());

            log.append("\nDungeon completed successfully.\n");
            log.append("Reward obtained: ")
                    .append(dungeon.getReward().getGold())
                    .append(" gold, ")
                    .append(dungeon.getReward().getExperience())
                    .append(" experience, ")
                    .append(dungeon.getReward().getHealthPotions())
                    .append(" health potion(s).\n");
        } else if (!hero.isAlive()) {
            log.append("\nThe hero has been defeated.\n");
        } else {
            log.append("\nThe battle ended without a clear winner.\n");
        }

        return log.toString();
    }

    private int generateDamage(int baseAttack) {
        int variation = random.nextInt(5) - 2;
        return Math.max(1, baseAttack + variation);
    }

    private int calculateActualDamage(int rawDamage, int defense) {
        return Math.max(1, rawDamage - defense);
    }
}