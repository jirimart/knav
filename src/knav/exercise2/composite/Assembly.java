package knav.exercise2.composite;

import java.util.ArrayList;
import java.util.List;

import static knav.Validation.requireNonNull;

public final class Assembly extends RocketPart {
    private final List<RocketPart> parts = new ArrayList<>();

    public Assembly(String name) {
        super(name);
    }

    public Assembly add(RocketPart part) {
        // a loop would make counting never end
        if (requireNonNull(part, "part").contains(this)) {
            throw new IllegalArgumentException("part must not contain the assembly it is added to");
        }
        part.attach();
        parts.add(part);
        return this;
    }

    @Override
    public int engineCount() {
        int total = 0;
        for (RocketPart part : parts) {
            total += part.engineCount();
        }
        return total;
    }

    @Override
    protected boolean contains(RocketPart part) {
        return super.contains(part) || parts.stream().anyMatch(child -> child.contains(part));
    }

    @Override
    protected void print(String indent) {
        super.print(indent);
        for (RocketPart part : parts) {
            part.print(indent + "  ");
        }
    }
}
