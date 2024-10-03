package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * This is the Life Steal Weapon Art.
 * @author Justin Tan
 */
public class LifeStealWeaponArt implements WeaponArt{

    /**
     * Mana cost to execute the weapon art.
     */
    private static final int MANA_COST = 10;

    /**
     * Amount of heal that will be received after executing the Weapon Art.
     */
    private static final int HEAL_AMOUNT = 20;

    /**
     * Method that returns the mana required for the weapon art to be executed.
     * @return Value of mana cost.
     */
    @Override
    public int getManaRequired() {
        return MANA_COST;
    }

    /**
     * Method that handles the main effect of executing the weapon art itself by healing the attacker.
     * @param attacker - Actor that uses the weapon art.
     * @param target - Actor that will be damaged by the weapon art.
     * @param map - Game Map of the current program.
     * @return String consisting of the amount of heals received by the attacker.
     */
    @Override
    public String specialEffect(Actor attacker, Actor target, GameMap map) {
        attacker.heal(HEAL_AMOUNT);
        attacker.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, MANA_COST);
        return "Lifesteal applied: Healed " + HEAL_AMOUNT + "HP.";
    }

    /**
     * Method that gets the name of the weapon art.
     * @return Name of the weapon art.
     */
    @Override
    public String getName() {
        return "Lifesteal";
    }
}
