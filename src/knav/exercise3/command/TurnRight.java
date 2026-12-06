package knav.exercise3.command;

import static knav.Validation.requireAtLeast;

public final class TurnRight extends RoverCommand {
    private final int degrees;

    public TurnRight(Rover rover, int degrees) {
        super(rover);
        this.degrees = requireAtLeast(degrees, 1, "angle");
    }

    @Override
    public void execute() {
        rover.turnRight(degrees);
    }

    @Override
    public void undo() {
        rover.turnLeft(degrees);
    }
}
