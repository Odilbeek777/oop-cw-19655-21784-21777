package commands;

// Command pattern: every customisation is an object that can be done and undone.
public interface Command {

    void execute();

    void undo();

    String getName();
}