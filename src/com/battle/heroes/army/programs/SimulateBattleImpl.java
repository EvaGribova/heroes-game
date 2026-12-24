package com.battle.heroes.army.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        boolean playerAlive = true;
        boolean computerAlive = true;

        while (playerAlive && computerAlive) {
            List<Unit> fighters = new ArrayList<>();
            for (Unit u : playerArmy.getUnits()) {
                if (u.isAlive()) fighters.add(u);
            }
            for (Unit u : computerArmy.getUnits()) {
                if (u.isAlive()) fighters.add(u);
            }

            fighters.sort((a, b) -> Integer.compare(b.getBaseAttack(), a.getBaseAttack()));

            for (Unit unit : fighters) {
                if (!unit.isAlive()) continue;

                unit.getProgram().attack();

                playerAlive = false;
                for (Unit u : playerArmy.getUnits()) {
                    if (u.isAlive()) { playerAlive = true; break; }
                }
                computerAlive = false;
                for (Unit u : computerArmy.getUnits()) {
                    if (u.isAlive()) { computerAlive = true; break; }
                }
                if (!playerAlive || !computerAlive) break;
            }
        }
    }
}