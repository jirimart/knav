package knav.exercise3.command;

import static knav.Validation.requireNonBlank;

public final class Rover {
    private final String name;

    public Rover(String name) {
        this.name = requireNonBlank(name, "name");
    }

    // only commands call these, and the commands check the values
    void driveForward(int meters) {
        report("drives " + meters + " m forward");
    }

    void driveBack(int meters) {
        report("drives " + meters + " m back");
    }

    void turnRight(int degrees) {
        report("turns " + degrees + " degrees right");
    }

    void turnLeft(int degrees) {
        report("turns " + degrees + " degrees left");
    }

    private void report(String move) {
        System.out.println(name + " " + move);
    }
}
