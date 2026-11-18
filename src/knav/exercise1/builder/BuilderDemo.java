package knav.exercise1.builder;

import knav.Rejection;

public final class BuilderDemo {
    public static void run() {
        Rocket falconHeavy = new Rocket.Builder("Falcon Heavy")
                .engines(27)
                .boosters(2)
                .reusable(true)
                .payload("STP-2") // 24 satellites for the US Space Test Program
                .build();

        Rocket falcon9 = new Rocket.Builder("Falcon 9")
                .engines(9)
                .reusable(true)
                .payload("Transiting Exoplanet Survey Satellite")
                .build();

        Rocket vegaC = new Rocket.Builder("Vega-C").build();

        System.out.println(falconHeavy);
        System.out.println(falcon9);
        System.out.println(vegaC);

        Rejection.show(() -> new Rocket.Builder(null).engines(-5).boosters(-1).build());
        Rejection.show(() -> new Rocket.Builder("Falcon 9").engines(9).boosters(-1).build());
    }
}
