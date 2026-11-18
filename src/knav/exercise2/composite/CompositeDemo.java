package knav.exercise2.composite;

import knav.Rejection;

public final class CompositeDemo {
    public static void run() {
        Assembly firstStage = new Assembly("first stage")
                .add(core("side booster"))
                .add(core("center core"))
                .add(core("side booster"));

        RocketPart falconHeavy = new Assembly("Falcon Heavy")
                .add(firstStage)
                .add(new Assembly("second stage").add(new EngineGroup("Merlin Vacuum", 1)));

        falconHeavy.print();
        System.out.println("Engines at liftoff: " + firstStage.engineCount());

        Rejection.show(() -> new EngineGroup("Merlin 1D", 0));
        Rejection.show(() -> new Assembly("payload fairing").add(null));
        Rejection.show(() -> firstStage.add(falconHeavy));
        Rejection.show(() -> new Assembly("spare").add(firstStage));
    }

    private static Assembly core(String name) {
        return new Assembly(name).add(new EngineGroup("Merlin 1D", 9));
    }
}
