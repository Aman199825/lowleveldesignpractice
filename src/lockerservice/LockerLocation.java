package lockerservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LockerLocation {
    private final String id;

    public List<Compartment> getCompartments() {
        return compartments;
    }

    public String getId() {
        return id;
    }

    private List<Compartment> compartments = new ArrayList<>();
    public LockerLocation() {
        this.id = UUID.randomUUID().toString();
    }

    public void addCompartment(Compartment compartment) {
        compartments.add(compartment);
    }

    public Optional<Compartment> findAvailableCompartment(Package pkg) {
        for(Compartment c: compartments) {
            if(c.canFitPackage(pkg)) {
                return Optional.of(c);
            }
        }
    }

    public void cleanupExpiredPackages() {
        for(Compartment c: compartments) {
            if(c.isExpired()) {
                c.release();
            }
        }
    }

}
