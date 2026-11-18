package knav.exercise2.composite;

import static knav.Validation.requireAtLeast;

public final class EngineGroup extends RocketPart {
    private final int count;

    public EngineGroup(String model, int count) {
        super(model);
        this.count = requireAtLeast(count, 1, "engine count");
    }

    @Override
    public int engineCount() {
        return count;
    }
}
