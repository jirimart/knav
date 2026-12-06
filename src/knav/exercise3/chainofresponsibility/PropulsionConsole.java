package knav.exercise3.chainofresponsibility;

public final class PropulsionConsole extends Console {
    public PropulsionConsole() {
        super("Propulsion");
    }

    @Override
    protected boolean isGo(LaunchConditions conditions) {
        return conditions.propellantLoaded();
    }
}
