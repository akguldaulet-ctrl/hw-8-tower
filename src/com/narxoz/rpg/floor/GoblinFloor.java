package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.*;

public class GoblinFloor extends TowerFloor {

    protected void announce(Hero hero) {
        System.out.println(hero.getName() + " enters Goblin Floor!");
    }

    protected void setup(Hero hero) {}

    protected Monster createMonster() {
        return new Monster("Goblin", 30);
    }

    protected void resolveChallenge(Hero hero, Monster monster) {
        while (monster.getHp() > 0) {
            monster.takeDamage(hero.attack());
        }
        hero.takeDamage(15);
    }

    protected String awardLoot(Hero hero) {
        return "Gold +10";
    }
}