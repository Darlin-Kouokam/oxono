package oxono.model.command;

import java.util.Stack;

/**
 * The CommandManager class is responsible for managing the execution, undoing, and redoing of commands.
 * It maintains two stacks: one for undoable commands and one for redoable commands.
 */
public class CommandManager {
    private Stack<Command> undoStack;
    private Stack<Command> redoStack;

    /**
     * Constructs a CommandManager with empty undo and redo stacks.
     */
    public CommandManager() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    /**
     * Executes the specified command and adds it to the undo stack.
     * Clears the redo stack.
     *
     * @param command the command to be executed
     */
    public void doCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    /**
     * Undoes the last executed command, if any, and adds it to the redo stack.
     *
     * @return the command that was undone, or null if no command was undone
     */
    public Command undo() {
        Command command = null;
        if (!undoStack.isEmpty()) {
            System.out.println(undoStack.peek());
            command = undoStack.pop();
            command.unexecute();
            redoStack.push(command);
        }
        return command;
    }

    /**
     * Redoes the last undone command, if any, and adds it to the undo stack.
     *
     * @return the command that was redone, or null if no command was redone
     */
    public Command redo() {
        Command command = null;
        if (!redoStack.isEmpty()) {
            command = redoStack.pop();
            command.execute();
            undoStack.push(command);
        }
        return command;
    }

    /**
     * Checks if there are any commands that can be undone.
     *
     * @return true if there are commands that can be undone, false otherwise
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Checks if there are any commands that can be redone.
     *
     * @return true if there are commands that can be redone, false otherwise
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}