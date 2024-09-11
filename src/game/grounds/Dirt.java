package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.utils.Ability;

/**
 * A class that represents bare dirt.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-09-01
 */
public class Dirt extends Ground {

    /**
     * Constructor.
     */
    public Dirt() {

        super('.', "Dirt");
        this.addCapability(Ability.BURNABLE);
    }
}