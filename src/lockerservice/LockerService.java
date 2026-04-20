package lockerservice;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

public class LockerService {
    private final Map<String, LockerLocation> locations = new HashMap<>();

    public void addLocation(LockerLocation location) {
        locations.put(location.toString(), location);
    }

    public boolean deliverPackage(String locationId, Package pkg) {
        LockerLocation location = locations.get(locationId);
        if(location == null ) {
            return false;
        }
        Optional<Compartment> compartment= location.findAvailableCompartment(pkg);
        if(compartment.isEmpty()) {
            return false;
        }
        String code = generateAccessCode();
        compartment.get().assignPackage(pkg, code);
        return true;
    }

    public boolean pickupPackage(String locationId, String code) {
        LockerLocation location = locations.get(locationId);
        if(location == null) {
            return false;
        }
        for(Compartment c: location.getCompartments()) {
            if(c.open(code)) {
                return true;
            }
        }
        return false;
    }

    private String generateAccessCode() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }
}
