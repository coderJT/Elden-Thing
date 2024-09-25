package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Spawnable;
import game.actors.ManFly;
import game.actors.Spirit;
import game.utils.Maps;

import java.util.List;
import java.util.Random;

public class Graveyard extends Ground implements Spawnable {

    private int SPAWN_SPIRIT_CHANCE = 20;

    private int SPAWN_MANFLY_CHANCE = 15;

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
        //System.out.println(location.map());
    }

    @Override
    public void spawn(Location location) {
        Random random = new Random();

        if (location.map().toString().equals("Belurat, Tower Settlement") && random.nextInt(100) < SPAWN_SPIRIT_CHANCE && !location.containsAnActor()) {
            //System.out.println("Spawning spirit");
            location.addActor(new Spirit(target));

//            List<Exit> exits = location.getExits();
//
//            for (int i = 0; i < exits.size(); i++) {
//                //if (exits.get(i).getDestination().containsAnActor()){
//                    // Spawn a spirit at the location and set the target of spirit to attack
//                    // location.addActor(new Spirit(exits.get(i).getDestination().getActor()));
//
//                }
            } else if (location.map().toString().equals("Belurat Sewers") && random.nextInt(100) < SPAWN_MANFLY_CHANCE && !location.containsAnActor()){
            //System.out.println("spawning manfly");
            location.addActor(new ManFly(target));
        }

        }

}
