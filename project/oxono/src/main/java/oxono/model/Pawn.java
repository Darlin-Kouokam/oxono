package oxono.model;

/**
 * The Pawn class represents a pawn in the Oxono game.
 * It extends the OxonoObject class and has a color associated with it.
 */
public class Pawn extends OxonoObject {
    private Color color;

    /**
     * Constructs a Pawn instance with the specified symbol and color.
     *
     * @param symbol the symbol associated with the pawn
     * @param color the color of the pawn
     */
    public Pawn(Symbol symbol, Color color) {
        super(symbol);
        this.color = color;
    }

    /**
     * Gets the color of the pawn.
     *
     * @return the color of the pawn
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Returns a string representation of the pawn.
     *
     * @return a string representation of the pawn
     */
    @Override
    public String toString() {
        return String.valueOf(getSymbol());
    }
}