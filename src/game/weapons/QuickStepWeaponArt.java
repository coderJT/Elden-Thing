package game.weapons;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

public class QuickStepWeaponArt implements WeaponArt{

    private static final int MANA_COST = 0;

    @Override
    public int getManaRequired() {
        return MANA_COST;
    }

    @Override
    public String specialEffect(Actor attacker, Actor target, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        for (Exit exit : map.locationOf(attacker).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(attacker)) {
                actions.add(exit.getDestination().getMoveAction(attacker, "around", exit.getHotKey()));
            }
        }

        if (!actions.isEmpty()) {
            Random random = new Random();
            return actions.get(random.nextInt(actions.size())).execute(attacker, map);
        }
        else {
            return null;
        }
    }

    @Override
    public String getName() {
        return "Quick Step";
    }
}
