package knav.exercise4.observer;

import java.util.ArrayList;
import java.util.List;

import static knav.Validation.requireNonNull;

public final class Telemetry {
    private final List<FlightListener> listeners = new ArrayList<>();

    public void subscribe(FlightListener listener) {
        if (listeners.contains(requireNonNull(listener, "listener"))) {
            throw new IllegalArgumentException("listener is already subscribed");
        }
        listeners.add(listener);
    }

    public void unsubscribe(FlightListener listener) {
        if (!listeners.remove(requireNonNull(listener, "listener"))) {
            throw new IllegalArgumentException("listener is not subscribed");
        }
    }

    public void report(FlightEvent event) {
        requireNonNull(event, "event");
        System.out.println("Event: " + event);
        // a copy, so a listener can unsubscribe while it is being notified
        for (FlightListener listener : List.copyOf(listeners)) {
            listener.onEvent(event);
        }
    }
}
