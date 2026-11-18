package knav.exercise2.adapter;

import static knav.Validation.requireNonNull;

public final class ImperialThrusterAdapter implements MetricThruster {
    private static final double NEWTONS_PER_POUND_FORCE = 4.4482216152605;

    private final ImperialThruster thruster;

    public ImperialThrusterAdapter(ImperialThruster thruster) {
        this.thruster = requireNonNull(thruster, "thruster");
    }

    @Override
    public double impulseNewtonSeconds() {
        return thruster.impulsePoundForceSeconds() * NEWTONS_PER_POUND_FORCE;
    }
}
