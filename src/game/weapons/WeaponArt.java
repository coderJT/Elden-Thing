package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * This is the WeaponArt interface. It is used to provide a basic structure of
 * Weapon Arts instances such as LifeStealWeaponArt.
 * @author Justin Tan
 */
public interface WeaponArt {
    /**
     * Method to get the mana required for the weapon art to be executed.
     * @return Value of mana cost.
     */
    int getManaRequired();

    /**
     * Main method that handles the effect of executing the weapon art.
     * @param attacker - Actor that uses the weapon art.
     * @param target - Actor that will be damaged by the weapon art.
     * @param map - Game Map of the current program.
     * @return String consisting of the result after executing the weapon art.
     */
    String specialEffect(Actor attacker, Actor target, GameMap map);

    /**
     * Method that gets the name of the weapon art.
     * @return Name of the weapon art.
     */
    String getName();
}
