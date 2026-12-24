package com.battle.heroes.army.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> result = new ArrayList<>();
        for (List<Unit> row : unitsByRow) {
            for (int i = 0; i < row.size(); i++) {
                Unit unit = row.get(i);
                if (unit == null || !unit.isAlive()) {
                    continue;
                }
                if (isLeftArmyTarget) {
                    boolean someoneOnRight = false;
                    for (int j = i + 1; j < row.size(); j++) {
                        Unit other = row.get(j);
                        if (other != null && other.isAlive()) {
                            someoneOnRight = true;
                            break;
                        }
                    }
                    if (!someoneOnRight) {
                        result.add(unit);
                    }
                } else {
                    boolean someoneOnLeft = false;
                    for (int j = 0; j < i; j++) {
                        Unit other = row.get(j);
                        if (other != null && other.isAlive()) {
                            someoneOnLeft = true;
                            break;
                        }
                    }
                    if (!someoneOnLeft) {
                        result.add(unit);
                    }
                }
            }
        }
        return result;
    }
}
