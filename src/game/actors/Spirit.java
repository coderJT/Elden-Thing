package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.behaviours.WanderBehaviour;
import game.weapons.BareFist;

public class Spirit extends Enemy {

    public Spirit(Actor target) {
        super("Spirit", '&', 100, target);
        this.behaviours.put(SECOND_PRIORITY, new WanderBehaviour());

        this.setIntrinsicWeapon(new BareFist());
    }


}
