package knav.exercise4.observer;

public final class MissionControl implements FlightListener {
    @Override
    public void onEvent(FlightEvent event) {
        System.out.println("Mission control: " + event);
    }
}
