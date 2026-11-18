package knav.exercise1.prototype;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static knav.Validation.requireNonBlank;

// 🚀
public final class LaunchVehicle implements Prototype<LaunchVehicle> {
    private final String name;
    private String mission;
    private final List<String> payloads;

    public LaunchVehicle(String name, String mission) {
        this.name = requireNonBlank(name, "name");
        setMission(mission);
        this.payloads = new ArrayList<>();
    }

    // used by copy(), the source is already valid
    private LaunchVehicle(LaunchVehicle source) {
        this.name = source.name;
        this.mission = source.mission;
        // deep copy
        this.payloads = new ArrayList<>(source.payloads);
    }

    @Override
    public LaunchVehicle copy() {
        return new LaunchVehicle(this);
    }

    public void setMission(String mission) {
        this.mission = requireNonBlank(mission, "mission");
    }

    public void addPayload(String payload) {
        payloads.add(requireNonBlank(payload, "payload"));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        LaunchVehicle vehicle = (LaunchVehicle) other;
        return Objects.equals(name, vehicle.name)
                && Objects.equals(mission, vehicle.mission)
                && Objects.equals(payloads, vehicle.payloads);
    }

    // required whenever equals is overridden
    @Override
    public int hashCode() {
        return Objects.hash(name, mission, payloads);
    }

    @Override
    public String toString() {
        return name + " [" + mission + "] payloads: " + payloads;
    }
}
