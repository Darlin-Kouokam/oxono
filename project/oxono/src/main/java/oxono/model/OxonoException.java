package oxono.model;

/**
 * The OxonoException class represents a custom runtime exception for the Oxono game.
 */
public class OxonoException extends RuntimeException {
    /**
     * Constructs a new OxonoException with the specified detail message.
     *
     * @param message the detail message
     */
    public OxonoException(String message) {
        super(message);
    }
}