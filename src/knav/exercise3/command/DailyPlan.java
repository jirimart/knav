package knav.exercise3.command;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import static knav.Validation.requireNonNull;

public final class DailyPlan {
    private final List<RoverCommand> commands = new ArrayList<>();
    private final Deque<RoverCommand> history = new ArrayDeque<>();

    public DailyPlan add(RoverCommand command) {
        commands.add(requireNonNull(command, "command"));
        return this;
    }

    public void run() {
        for (RoverCommand command : commands) {
            command.execute();
            history.push(command);
        }
    }

    public void undoLast() {
        if (history.isEmpty()) {
            throw new IllegalStateException("nothing to undo");
        }
        history.pop().undo();
    }
}
