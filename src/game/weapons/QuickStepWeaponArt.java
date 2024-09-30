package game.weapons;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.Random;

/**
 * This is the Quick Step Weapon Art.
 * @author Justin Tan
 */
public class QuickStepWeaponArt implements WeaponArt{

    /**
     * Mana cost to execute the weapon art.
     */
    private static final int MANA_COST = 0;

    /**
     * Method that returns the mana required for the weapon art to be executed.
     * @return Value of mana cost.
     */
    @Override
    public int getManaRequired() {
        return MANA_COST;
    }

    /**
     * Method that handles the main effect of executing the weapon art itself by moving the attacker to random surroundings.
     * @param attacker - Actor that uses the weapon art.
     * @param target - Actor that will be damaged by the weapon art.
     * @param map - Game Map of the current program.
     * @return String consisting of the result after moving the attacker to random positions.
     */
    @Override
    public String specialEffect(Actor attacker, Actor target, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        for (Exit exit : map.locationOf(attacker).getExits()) {
            if (exit.getDestination().canActorEnter(attacker)) {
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

    /**
     * Method that gets the name of the weapon art.
     * @return Name of the weapon art.
     */
    @Override
    public String getName() {
        return "Quick Step";
    }
}
