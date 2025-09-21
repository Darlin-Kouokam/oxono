package oxono.model;

/**
 * The OxonoEvent enum represents the different events that can occur in the game.
 */
public enum OxonoEvent {
    /**
     * The event when the game starts.
     */
    GAME_START,

    /**
     * The event when the game is over.
     */
    GAME_OVER,

    /**
     * The event when a pawn is inserted.
     */
    INSERT,

    /**
     * The event when a totem is moved.
     */
    MOVE,

    /**
     * The event when a move is undone.
     */
    UNDO_MOVE,

    /**
     * The event when an insert is undone.
     */
    UNDO_INSERT,

    /**
     * The event when a move is redone.
     */
    REDO_MOVE,

    /**
     * The event when an insert is redone.
     */
    REDO_INSERT,

    /**
     * The event when the game ends in a draw.
     */
    DRAW,

    /**
     * The event when help is requested.
     */
    HELP;
}