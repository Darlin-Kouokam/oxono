package oxono.model;

/**
 * The GameState enum represents the different states that the game can be in.
 */
public enum GameState {
    /**
     * The state when a player is moving a totem.
     */
    MOVE,

    /**
     * The state when a player is inserting a pawn.
     */
    INSERT,

    /**
     * The state when the game is over.
     */
    GAME_OVER,

    /**
     * The state when the game is a draw.
     */
    DRAW
}