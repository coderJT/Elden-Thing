package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.effects.PoisonEffect;
import game.utils.Ability;

/**
 * A class representing a poison swamp
 * @author Bryan Lau
 */
public class PoisonSwamp extends Ground {

    private final int DAMAGE = 5;

    /**
     * Constructor.
     */
    public PoisonSwamp() {
        super('+', "poison swamp");
    }

    /**
     * Applies a poison status effect to the actor on it
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        if (location.containsAnActor() && location.getActor().hasCapability(Ability.CAN_BE_POISONED)) {
            location.getActor().addStatusEffect(new PoisonEffect(DAMAGE, 3));
        }
    }
}
