package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;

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

        if (count > 3) {
            actor.removeStatusEffect(this);
        }

        actor.hurt(DAMAGE);

        if (!actor.isConscious()) {
            actor.unconscious(location.map());
        }
    }
}
