package com.battle.heroes.army.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    private static final int MIN_ROW = 1;
    private static final int MAX_ROW = 19;
    private static final int MAX_PER_TYPE = 11;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        List<Unit> sorted = new ArrayList<>(unitList);
        sorted.sort(Comparator.comparingDouble((Unit u) -> (double) u.getHealth() / u.getCost()).reversed());

        Army army = new Army();
        int points = 0;
        Set<String> busy = new HashSet<>();

        for (Unit type : sorted) {
            int count = 0;
            outer:
            for (int column : columnOrder(type)) {
                for (int row : rowOrder(column)) {
                    if (points + type.getCost() > maxPoints || count >= MAX_PER_TYPE) break outer;
                    if (!busy.add(column + ":" + row)) continue;

                    army.getUnits().add(new Unit(
                            type.getName() + " " + (count + 1),
                            type.getUnitType(),
                            type.getHealth(),
                            type.getBaseAttack(),
                            type.getCost(),
                            type.getAttackType(),
                            type.getAttackBonuses(),
                            type.getDefenceBonuses(),
                            column,
                            row));
                    points += type.getCost();
                    count++;
                }
            }
        }
        army.setPoints(points);
        return army;
    }

    private int[] columnOrder(Unit type) {
        if ("Ranged combat".equals(type.getAttackType())) return new int[]{0, 1, 2};
        if (type.getName().contains("Knight")) return new int[]{2, 1, 0};
        return new int[]{1, 2, 0};
    }

    private int[] rowOrder(int column) {
        int[] rows = new int[MAX_ROW - MIN_ROW + 1];
        int idx = 0;
        int start = (column == 2) ? 2 : 1;
        for (int r = start; r <= MAX_ROW; r += 2) rows[idx++] = r;
        for (int r = (start == 2 ? 1 : 2); r <= MAX_ROW && idx < rows.length; r += 2) rows[idx++] = r;
        return rows;
    }
}
