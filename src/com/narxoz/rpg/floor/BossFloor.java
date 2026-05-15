package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.*;

public class BossFloor extends TowerFloor {

    protected void announce(Hero hero) {
        System.out.println(hero.getName() + " faces the BOSS!");
    }

    protected void setup(Hero hero) {}

    protected Monster createMonster() {
        return new Monster("Dragon", 80);
    }

    protected void resolveChallenge(Hero hero, Monster monster) {
        while (monster.getHp() > 0) {
            monster.takeDamage(hero.attack());
            hero.takeDamage(20);
        }
    }

    protected String awardLoot(Hero hero) {
        return "Legendary Sword";
    }
}