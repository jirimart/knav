package knav.exercise3.command;

import static knav.Validation.requireNonNull;

public abstract class RoverCommand {
    protected final Rover rover;

    protected RoverCommand(Rover rover) {
        this.rover = requireNonNull(rover, "rover");
    }

    public abstract void execute();

    public abstract void undo();
}
