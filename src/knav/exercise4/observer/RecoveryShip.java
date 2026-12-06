package knav.exercise4.observer;

public final class RecoveryShip implements FlightListener {
    @Override
    public void onEvent(FlightEvent event) {
        if (event == FlightEvent.STAGE_SEPARATION) {
            System.out.println("Recovery ship: waiting for the booster to land");
        }
    }
}
