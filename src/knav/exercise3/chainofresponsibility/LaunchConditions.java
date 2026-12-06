package knav.exercise3.chainofresponsibility;

import static knav.Validation.requireAtLeast;

public record LaunchConditions(int windKmh, boolean rangeClear, boolean propellantLoaded) {
    public LaunchConditions {
        requireAtLeast(windKmh, 0, "wind speed");
    }
}
