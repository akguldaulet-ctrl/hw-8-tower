package com.narxoz.rpg.combatant;

import com.narxoz.rpg.state.*;

public class Hero {

    private String name;
    private int hp;
    private HeroState state;

    public Hero(String name) {
        this.name = name;
        this.hp = 100;
        this.state = new NormalState();
    }

    public void takeDamage(int dmg) {
        hp -= dmg / state.defenseMultiplier();
        if (hp < 0) hp = 0;
        state = state.nextState(this, null);
    }

    public int attack() {
        return 10 * state.attackMultiplier();
    }

    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    public HeroState getState() {
        return state;
    }
}