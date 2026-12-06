package knav.exercise3.chainofresponsibility;

import knav.Rejection;

public final class ChainOfResponsibilityDemo {
    public static void run() {
        Console poll = new WeatherConsole();
        poll.setNext(new RangeConsole()).setNext(new PropulsionConsole());

        announce(poll.poll(new LaunchConditions(20, true, true)));
        // a boat in the hazard area
        announce(poll.poll(new LaunchConditions(20, false, true)));

        Rejection.show(() -> poll.setNext(new RangeConsole()));
        Rejection.show(() -> new LaunchConditions(-5, true, true));
    }

    private static void announce(boolean go) {
        System.out.println(go ? "Go for launch" : "Launch scrubbed");
    }
}
