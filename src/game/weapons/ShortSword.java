package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.PickUpAction;
import game.utils.PlayerAttributes;

/**
 * A class that represents the Short Sword weapon.
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-28
 */
public class ShortSword extends WeaponItem {

    /**
     * The required strength to pick up the Short Sword
     */
    private final int REQUIRED_STRENGTH = 10;

    /**
     * Constructor.
     */
    public ShortSword(WeaponArt weaponArt) {
        super("Short Sword", '!', 100, "slashes", 75, weaponArt);
    }


    /**
     * Get the PickUpAction of the Short Sword if the actor has the required strength to pick up the Short Sword.
     * @param actor the actor that picks up the Short Sword
     * @return the PickUpAction of the Short Sword if the actor has the required strength to pick up the Short Sword, null otherwise
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        if (actor.getAttribute(PlayerAttributes.STRENGTH) >= REQUIRED_STRENGTH) {
            return new PickUpAction(this);
        }
        return null;
    }

    /**
     * Get the string representation of the Short Sword
     * @return the string representation of the Short Sword
     */
    @Override
    public String toString() {
        return "Short Sword";
    }
}