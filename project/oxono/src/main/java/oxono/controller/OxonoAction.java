package oxono.controller;

/**
 * The OxonoAction enum represents various actions that can be performed in the game.
 * Each action is associated with a regular expression pattern for matching user input.
 */
public enum OxonoAction {
    /**
     * Represents the move action with a regex pattern to match the move command.
     */
    MOVE("^move\\s+([XO])\\s+([0-5])\\s+([0-5])$"),

    /**
     * Represents the insert action with a regex pattern to match the insert command.
     */
    INSERT("^insert\\s+([0-5])\\s([0-5])$"),

    /**
     * Represents the reset action with a regex pattern to match the reset command.
     */
    RESET("^reset$"),

    /**
     * Represents the help action with a regex pattern to match the help command.
     */
    HELP("^help$"),

    /**
     * Represents the show moves action with a regex pattern to match the show moves command.
     */
    SHOW_MOVES("^moves\\s+([XO])$"),

    /**
     * Represents the show inserts action with a regex pattern to match the show inserts command.
     */
    SHOW_INSERTS("^placements\\s+([XO])$"),

    /**
     * Represents the undo action with a regex pattern to match the undo command.
     */
    UNDO("undo$"),

    /**
     * Represents the redo action with a regex pattern to match the redo command.
     */
    REDO("redo$"),

    /**
     * Represents the quit action with a regex pattern to match the quit command.
     */
    QUIT("quit$");

    private final String regex;

    /**
     * Constructs an OxonoAction with the specified regex pattern.
     *
     * @param regex the regex pattern associated with the action
     */
    OxonoAction(String regex) {
        this.regex = regex;
    }

    /**
     * Returns the regex pattern associated with the action.
     *
     * @return the regex pattern
     */
    public String getRegex() {
        return regex;
    }
}
