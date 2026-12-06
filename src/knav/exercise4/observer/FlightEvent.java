package knav.exercise4.observer;

public enum FlightEvent {
    LIFTOFF("liftoff"),
    MAX_Q("Max-Q"),
    STAGE_SEPARATION("stage separation"),
    ORBIT("orbit reached");

    private final String label;

    FlightEvent(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
