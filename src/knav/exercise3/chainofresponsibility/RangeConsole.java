package knav.exercise3.chainofresponsibility;

public final class RangeConsole extends Console {
    public RangeConsole() {
        super("Range");
    }

    @Override
    protected boolean isGo(LaunchConditions conditions) {
        return conditions.rangeClear();
    }
}
