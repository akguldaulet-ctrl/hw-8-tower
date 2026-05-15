package com.narxoz.rpg.combatant;

public class Monster {

    private String name;
    private int hp;

    public Monster(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp < 0) hp = 0;
    }

    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }
}