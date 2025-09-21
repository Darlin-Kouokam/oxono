package oxono.model;

/**
 * The Position record represents a position on the game board with a row and column.
 */
public record Position(int row, int col) {

    /**
     * Constructs a Position instance with default values (0, 0).
     */
    public Position() {
        this(0, 0);
    }
}