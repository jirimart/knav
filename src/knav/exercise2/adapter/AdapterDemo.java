package knav.exercise2.adapter;

import knav.Rejection;

public final class AdapterDemo {
    public static void run() {
        ImperialThruster thruster = new ImperialThruster(10);
        double reported = thruster.impulsePoundForceSeconds();
        System.out.println("Thruster reports:     " + reported + " pound-force seconds");

        // the Mars Climate Orbiter was lost in 1999 because of this mistake
        System.out.println("Read without adapter: " + reported + " newton-seconds (wrong)");

        // navigate() does not accept the imperial thruster, the adapter makes it fit
        navigate(new ImperialThrusterAdapter(thruster));

        Rejection.show(() -> new ImperialThruster(-1));
        Rejection.show(() -> new ImperialThrusterAdapter(null));
    }

    private static void navigate(MetricThruster thruster) {
        System.out.println("Navigation receives:  " + thruster.impulseNewtonSeconds() + " newton-seconds");
    }
}
