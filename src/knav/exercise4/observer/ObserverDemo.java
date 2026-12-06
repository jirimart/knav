package knav.exercise4.observer;

import knav.Rejection;

public final class ObserverDemo {
    public static void run() {
        Telemetry telemetry = new Telemetry();
        FlightListener missionControl = new MissionControl();
        FlightListener recoveryShip = new RecoveryShip();
        telemetry.subscribe(missionControl);
        telemetry.subscribe(recoveryShip);

        telemetry.report(FlightEvent.LIFTOFF);
        telemetry.report(FlightEvent.MAX_Q);
        telemetry.report(FlightEvent.STAGE_SEPARATION);

        // the ship has what it needs and stops listening
        telemetry.unsubscribe(recoveryShip);
        telemetry.report(FlightEvent.ORBIT);

        Rejection.show(() -> telemetry.subscribe(missionControl));
        Rejection.show(() -> telemetry.unsubscribe(recoveryShip));
    }
}
