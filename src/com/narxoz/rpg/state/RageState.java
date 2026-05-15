package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public class RageState implements HeroState {

    public int attackMultiplier() {
        return 2;
    }

    public int defenseMultiplier() {
        return 1;
    }

    public HeroState nextState(Hero hero, Monster monster) {
        if (hero.getHp() <= 0) {
            return new NormalState();
        }
        return this;
    }

    public String name() {
        return "RAGE";
    }
}