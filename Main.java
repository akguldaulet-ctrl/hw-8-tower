package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.floor.*;

public class Main {

    public static void main(String[] args) {

        Hero hero = new Hero("Knight");

        TowerFloor floor1 = new GoblinFloor();
        TowerFloor floor2 = new BossFloor();

        FloorResult r1 = floor1.enter(hero);
        FloorResult r2 = floor2.enter(hero);

        System.out.println("Floor1 HP: " + r1.getHp() + " Loot: " + r1.getLoot());
        System.out.println("Floor2 HP: " + r2.getHp() + " Loot: " + r2.getLoot());
    }
}