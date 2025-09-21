package oxono.model.command;

/**
 * The Command interface provides a contract for executing and unexecuting commands.
 * Implementing classes should provide concrete implementations for the execute and unexecute methods.
 */
public interface Command {

    /**
     * Executes the command.
     */
    void execute();

    /**
     * Reverses the execution of the command.
     */
    void unexecute();
}