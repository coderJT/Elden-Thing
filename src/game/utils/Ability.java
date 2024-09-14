package game.utils;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player is capable jumping over walls, you can attach Ability.WALL_JUMP to the player class
 * @author Tan Wei Liang
 * @version 1.0
 * @since 2024-08-29
 */
public enum Ability {
    CAN_ENTER_FLOOR,
    BURNABLE,
    CAN_ATTACK,
    CAN_BE_POISONED,
    CAN_ENTER_MAPS
}