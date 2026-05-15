package com.narxoz.rpg.floor;

public class FloorResult {
    private final int hp;
    private final String loot;

    public FloorResult(int hp, String loot) {
        this.hp = hp;
        this.loot = loot;
    }

    public int getHp() {
        return hp;
    }

    public String getLoot() {
        return loot;
    }
}