package it.unicam.cs.mpgc.rpg119072;

import it.unicam.cs.mpgc.rpg119072.model.Hero;
import it.unicam.cs.mpgc.rpg119072.model.HeroClassType;
import it.unicam.cs.mpgc.rpg119072.service.HeroFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeroFactoryTest {

    @Test
    void createWarriorShouldCreateHeroWithExpectedStats() {
        HeroFactory heroFactory = new HeroFactory();

        Hero hero = heroFactory.createHero("Arthas", HeroClassType.WARRIOR);

        assertEquals("Arthas", hero.getName());
        assertEquals(HeroClassType.WARRIOR, hero.getHeroClassType());
        assertEquals(120, hero.getStats().getMaxHealth());
        assertEquals(16, hero.getStats().getAttack());
        assertEquals(6, hero.getStats().getDefense());
        assertEquals(2, hero.getInventory().getHealthPotions());
    }

    @Test
    void createHeroWithEmptyNameShouldThrowException() {
        HeroFactory heroFactory = new HeroFactory();

        assertThrows(IllegalArgumentException.class,
                () -> heroFactory.createHero("", HeroClassType.MAGE));
    }
}