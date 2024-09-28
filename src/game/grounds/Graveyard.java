package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Spawnable;
import game.actors.ManFly;
import game.actors.Spirit;
import java.util.Random;

public class Graveyard extends Ground implements Spawnable {

    private int SPAWN_SPIRIT_CHANCE = 20;

    private int SPAWN_MANFLY_CHANCE = 15;

    private int HUNDRED_PERCENT = 100;

    private Actor target;

    /**
     * Constructor
     */
    public Graveyard(Actor target) {
        super('n', "Graveyard");
        this.target = target;
    }

    @Override
    public void tick(Location location) {
        spawn(location);
    }

    @Override
    public void spawn(Location location) {
        Random random = new Random();

        if (location.map().toString().equals("Belurat, Tower Settlement") && random.nextInt(HUNDRED_PERCENT) < SPAWN_SPIRIT_CHANCE && !location.containsAnActor()) {
            location.addActor(new Spirit(target));

            } else if (location.map().toString().equals("Belurat Sewers") && random.nextInt(HUNDRED_PERCENT) < SPAWN_MANFLY_CHANCE && !location.containsAnActor()){
            location.addActor(new ManFly(target));
        }

        }

}
