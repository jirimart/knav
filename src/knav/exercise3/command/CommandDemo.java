package knav.exercise3.command;

import knav.Rejection;

public final class CommandDemo {
    public static void run() {
        Rover rover = new Rover("Perseverance");
        DailyPlan plan = new DailyPlan()
                .add(new Drive(rover, 25))
                .add(new TurnRight(rover, 90))
                .add(new Drive(rover, 10));

        // the plan is written on Earth and runs later on Mars
        System.out.println("Plan uplinked");
        plan.run();

        // a hazard is spotted, so the rover backs out of its last two moves
        plan.undoLast();
        plan.undoLast();

        Rejection.show(() -> new Drive(rover, 0));
        Rejection.show(() -> new TurnRight(rover, -90));
    }
}
