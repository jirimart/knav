package knav.exercise3.chainofresponsibility;

import static knav.Validation.requireNonBlank;
import static knav.Validation.requireNonNull;

public abstract class Console {
    private final String name;
    private Console next;

    protected Console(String name) {
        this.name = requireNonBlank(name, "name");
    }

    public final Console setNext(Console next) {
        if (requireNonNull(next, "next console").reaches(this)) {
            throw new IllegalArgumentException("consoles must not form a loop");
        }
        if (this.next != null) {
            throw new IllegalArgumentException("console already has a next console");
        }
        this.next = next;
        return next;
    }

    // the first no-go stops the poll, the consoles after it are not asked
    public final boolean poll(LaunchConditions conditions) {
        boolean go = isGo(requireNonNull(conditions, "conditions"));
        System.out.println(name + ": " + (go ? "go" : "no-go"));
        return go && (next == null || next.poll(conditions));
    }

    protected abstract boolean isGo(LaunchConditions conditions);

    private boolean reaches(Console console) {
        return this == console || (next != null && next.reaches(console));
    }
}
