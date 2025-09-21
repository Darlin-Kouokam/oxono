package oxono.model;

/**
 * The OxonoObject class is an abstract class that represents an object in the Oxono game.
 * Each OxonoObject has a symbol associated with it.
 */
public abstract class OxonoObject {
    private Symbol symbol;

    /**
     * Constructs an OxonoObject with the specified symbol.
     *
     * @param symbol the symbol associated with the object
     */
    public OxonoObject(Symbol symbol) {
        this.symbol = symbol;
    }

    /**
     * Gets the symbol associated with the object.
     *
     * @return the symbol associated with the object
     */
    public Symbol getSymbol() {
        return symbol;
    }
}