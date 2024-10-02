package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.utils.PlayerAttributes;

/**
 * A class that represents the Great Knife weapon.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public class GreatKnife extends WeaponItem {

    /**
     * The required strength to pick up the Great Knife
     */
    private final int REQUIRED_STRENGTH = 5;

    /**
     * Constructor.
     */
    public GreatKnife(WeaponArt weaponArt) {
            super("Great Knife", '†', 75, "stabs", 60, weaponArt);
    }

    /**
     * Get the PickUpAction of the Great Knife if the actor has the required strength to pick up the Great Knife.
     * @param actor the actor that picks up the Great Knife
     * @return the PickUpAction of the Great Knife if the actor has the required strength to pick up the Great Knife, null otherwise
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.getAttribute(PlayerAttributes.STRENGTH) >= REQUIRED_STRENGTH) {
            return new PickUpAction(this);
        }
        return null;
    }

    /**
     * Get the string representation of the Great Knife
     * @return the string representation of the Great Knife
     */
    @Override
    public String toString() {
        return "Great Knife" + (weaponArt != null ? " with " + weaponArt.getName() : " (No weapon art)");
    }
}
