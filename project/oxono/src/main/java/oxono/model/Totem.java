package oxono.model;

import java.util.Objects;

/**
 * The Totem class represents a totem in the Oxono game.
 * It extends the OxonoObject class and has a symbol associated with it.
 */
public class Totem extends OxonoObject {

    /**
     * Constructs a Totem instance with the specified symbol.
     *
     * @param symbol the symbol associated with the totem
     */
    public Totem(Symbol symbol) {
        super(symbol);
    }

    /**
     * Checks if this totem is equal to another object.
     * Two totems are considered equal if they have the same symbol.
     *
     * @param obj the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Totem other = (Totem) obj;
        return Objects.equals(this.getSymbol(), other.getSymbol());
    }

    /**
     * Returns a string representation of the totem.
     *
     * @return a string representation of the totem
     */
    @Override
    public String toString() {
        return String.valueOf(getSymbol());
    }
}