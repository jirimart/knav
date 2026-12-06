package knav.exercise4.templatemethod;

import static knav.Validation.requireNonBlank;

public abstract class LaunchSequence {
    private final String rocket;

    protected LaunchSequence(String rocket) {
        this.rocket = requireNonBlank(rocket, "rocket");
    }

    // final, so no rocket can skip a step or change the order
    public final void launch() {
        loadPropellant();
        step("final go/no-go poll");
        ignite();
        step("liftoff");
        afterLiftoff();
    }

    protected abstract void loadPropellant();

    protected abstract void ignite();

    // optional step, empty unless a rocket needs it
    protected void afterLiftoff() {
    }

    protected final void step(String description) {
        System.out.println(rocket + ": " + description);
    }
}
