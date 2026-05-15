package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public abstract class TowerFloor {

    public final FloorResult enter(Hero hero) {

        announce(hero);
        setup(hero);

        Monster monster = createMonster();
        resolveChallenge(hero, monster);

        String loot = awardLoot(hero);

        cleanup(hero);

        return new FloorResult(hero.getHp(), loot);
    }

    protected abstract void announce(Hero hero);
    protected abstract void setup(Hero hero);
    protected abstract Monster createMonster();
    protected abstract void resolveChallenge(Hero hero, Monster monster);
    protected abstract String awardLoot(Hero hero);

    protected void cleanup(Hero hero) {
        // optional hook
    }
}