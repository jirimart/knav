package knav.exercise4.templatemethod;

public final class Falcon9Launch extends LaunchSequence {
    public Falcon9Launch() {
        super("Falcon 9");
    }

    @Override
    protected void loadPropellant() {
        step("loading kerosene and liquid oxygen");
    }

    @Override
    protected void ignite() {
        step("9 engines ignite, clamps hold the rocket until the engines are checked");
    }

    @Override
    protected void afterLiftoff() {
        step("first stage flies back and lands for reuse");
    }
}
