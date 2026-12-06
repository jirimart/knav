package knav.exercise2.composite;

import static knav.Validation.requireNonBlank;

public abstract class RocketPart {
    private final String name;
    private boolean attached;

    protected RocketPart(String name) {
        this.name = requireNonBlank(name, "name");
    }

    final void attach() {
        if (attached) {
            throw new IllegalArgumentException("part already belongs to an assembly");
        }
        attached = true;
    }

    public abstract int engineCount();

    protected boolean contains(RocketPart part) {
        return this == part;
    }

    public final void print() {
        print("");
    }

    protected void print(String indent) {
        System.out.println(indent + name + " (engines: " + engineCount() + ")");
    }
}
