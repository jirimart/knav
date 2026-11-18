package knav.exercise2.adapter;

import static knav.Validation.requirePositive;

// represents another team's code that we cannot change
public final class ImperialThruster {
    private final double impulsePoundForceSeconds;

    public ImperialThruster(double impulsePoundForceSeconds) {
        this.impulsePoundForceSeconds = requirePositive(impulsePoundForceSeconds, "impulse");
    }

    public double impulsePoundForceSeconds() {
        return impulsePoundForceSeconds;
    }
}
