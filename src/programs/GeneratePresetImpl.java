package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        List<Unit> sorted = new ArrayList<>(unitList);
        sorted.sort((a, b) -> {
            double effA = (double) a.getHealth() / a.getCost();
            double effB = (double) b.getHealth() / b.getCost();
            return Double.compare(effB, effA);
        });

        Army army = new Army();
        int points = 0;
        for (Unit type : sorted) {
            int count = 0;
            while (points + type.getCost() <= maxPoints && count < 11) {
                Unit unit = new Unit(type.getName(), type.getUnitType(), type.getHealth(),
                        type.getBaseAttack(), type.getCost(), type.getAttackType(),
                        type.getAttackBonuses(), type.getDefenceBonuses(), 0, 0);
                unit.setAlive(true);
                army.getUnits().add(unit);
                points += type.getCost();
                count++;
            }
        }
        army.setPoints(points);
        return army;
    }
}