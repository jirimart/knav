package knav.exercise1.prototype;

import knav.Rejection;

public final class PrototypeDemo {
    public static void run() {
        LaunchVehicle original = new LaunchVehicle("Falcon 9", "Crew-13");
        original.addPayload("Crew Dragon");

        LaunchVehicle copy = original.copy();

        System.out.println("Different object: " + (copy != original));
        System.out.println("Equal values:     " + copy.equals(original));
        System.out.println("Same class:       " + (copy.getClass() == original.getClass()));

        copy.setMission("Crew-14");
        copy.addPayload("CubeSats");
        System.out.println("Original:         " + original);
        System.out.println("Copy:             " + copy);

        Rejection.show(() -> copy.setMission(" "));
        Rejection.show(() -> copy.addPayload(null));
    }
}
