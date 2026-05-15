package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public interface HeroState {
    int attackMultiplier();
    int defenseMultiplier();

    HeroState nextState(Hero hero, Monster monster);
    String name();
}