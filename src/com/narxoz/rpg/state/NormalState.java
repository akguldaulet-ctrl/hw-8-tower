package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public class NormalState implements HeroState {

    public int attackMultiplier() {
        return 1;
    }

    public int defenseMultiplier() {
        return 1;
    }

    public HeroState nextState(Hero hero, Monster monster) {
        if (hero.getHp() < 30) {
            return new RageState();
        }
        return this;
    }

    public String name() {
        return "NORMAL";
    }
}