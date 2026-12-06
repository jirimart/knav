package knav.exercise4.templatemethod;

public final class VegaCLaunch extends LaunchSequence {
    public VegaCLaunch() {
        super("Vega-C");
    }

    @Override
    protected void loadPropellant() {
        step("nothing to load, the solid motors already contain their propellant");
    }

    @Override
    protected void ignite() {
        step("solid motor ignites, it cannot be shut down");
    }
}
