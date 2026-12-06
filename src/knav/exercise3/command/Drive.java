package knav.exercise3.command;

import static knav.Validation.requireAtLeast;

public final class Drive extends RoverCommand {
    private final int meters;

    public Drive(Rover rover, int meters) {
        super(rover);
        this.meters = requireAtLeast(meters, 1, "distance");
    }

    @Override
    public void execute() {
        rover.driveForward(meters);
    }

    @Override
    public void undo() {
        rover.driveBack(meters);
    }
}
