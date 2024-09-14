package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;

public class PoisonEffect extends StatusEffect {
    private final int DAMAGE;

    private int count;

    public PoisonEffect(int damage) {
        super("poison");
        this.DAMAGE = damage;
        this.count = 0;
    }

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
