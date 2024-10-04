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
     * the maximum ticks of this effect
     */
    private final int MAX_TICKS;

    /**
     * Constructor
     * @param damage for poison effect
     */
    public PoisonEffect(int damage, int max_ticks) {
        super("poison");
        this.DAMAGE = damage;
        this.count = 0;
        this.MAX_TICKS = max_ticks;
    }

    /**
     * apply the poison effect on the actor
     * @param location the location where the actor with the status effect is currently standing
     * @param actor the actor holding the status effect
     */
    @Override
    public void tick(Location location, Actor actor) {
        count++;

        if (count > MAX_TICKS) {
            actor.removeStatusEffect(this);
        } else {
            actor.hurt(DAMAGE);
            if (!actor.isConscious()) {
                actor.unconscious(location.map());
            }
        }
    }
}

