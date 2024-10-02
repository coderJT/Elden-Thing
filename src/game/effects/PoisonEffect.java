package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Objects;

/**
 * A class representing poison status effect
 * @author Bryan Lau
 */
public class PoisonEffect extends StatusEffect {

    /**
     * damage for this effect
     */
    private final int DAMAGE;

    /**
     * the counter keep track as a tick
     */
    private int count;

    /**
     * Constructor
     * @param damage for poison effect
     */
    public PoisonEffect(int damage) {
        super("poison");
        this.DAMAGE = damage;
        this.count = 0;
    }

    /**
     * apply the poison effect on the actor
     * @param location the location where the actor with the status effect is currently standing
     * @param actor the actor holding the status effect
     */
    @Override
    public void tick(Location location, Actor actor) {
        count++;

        // check if the conscious actor is on poison swamp which the damage lasts for 3 turns
        if (count > 3 && actor.isConscious()) {
            actor.removeStatusEffect(this);
        }

        // check if the conscious actor is stung by man-fly which is at the actor's surroundings and the damage lasts for 2 turns
        for (Exit exit : location.getExits()){
            if ( exit.getDestination().containsAnActor()
                    && (exit.getDestination().getActor().getDisplayChar() == '%')
                    && count > 1 && actor.isConscious())  {
                actor.removeStatusEffect(this);
            }
        }

        actor.hurt(DAMAGE);

        if (!actor.isConscious()) {
            actor.unconscious(location.map());
        }
    }
}
