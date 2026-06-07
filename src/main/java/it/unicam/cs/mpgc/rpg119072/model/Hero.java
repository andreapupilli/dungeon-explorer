package it.unicam.cs.mpgc.rpg119072.model;

/**
 * Represents the hero controlled by the player.
 */
public class Hero {

    private String name;
    private HeroClassType heroClassType;
    private Stats stats;
    private Inventory inventory;
    private int level;
    private int experience;
    private int gold;

    public Hero() {
        // Required for JSON deserialization.
    }

    public Hero(String name, HeroClassType heroClassType, Stats stats) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Hero name cannot be empty.");
        }
        if (heroClassType == null) {
            throw new IllegalArgumentException("Hero class cannot be null.");
        }
        if (stats == null) {
            throw new IllegalArgumentException("Stats cannot be null.");
        }

        this.name = name;
        this.heroClassType = heroClassType;
        this.stats = stats;
        this.inventory = new Inventory(2);
        this.level = 1;
        this.experience = 0;
        this.gold = 0;
    }

    public void gainReward(Reward reward) {
        if (reward == null) {
            return;
        }

        this.gold += reward.getGold();
        this.experience += reward.getExperience();
        this.inventory.addHealthPotions(reward.getHealthPotions());

        checkLevelUp();
    }

    public void addGold(int amount) {
        if (amount > 0) {
            this.gold += amount;
        }
    }

    private void checkLevelUp() {
        int requiredExperience = level * 100;

        while (experience >= requiredExperience) {
            experience -= requiredExperience;
            level++;

            stats.increaseMaxHealth(10);
            stats.increaseAttack(2);
            stats.increaseDefense(1);

            requiredExperience = level * 100;
        }
    }

    public boolean isAlive() {
        return stats != null && stats.isAlive();
    }

    public void restoreFullHealth() {
        if (stats != null) {
            stats.heal(stats.getMaxHealth());
        }
    }

    public String getName() {
        return name;
    }

    public HeroClassType getHeroClassType() {
        return heroClassType;
    }

    public Stats getStats() {
        return stats;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public int getGold() {
        return gold;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHeroClassType(HeroClassType heroClassType) {
        this.heroClassType = heroClassType;
    }

    public void setStats(Stats stats) {
        this.stats = stats;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }
}