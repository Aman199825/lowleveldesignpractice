package lockerservice;

import java.util.UUID;

public class Compartment {
    private final String id;
    private final CompartmentSize size;
    private final Dimension dimension;
    private CompartmentStatus status;
    private Package currentPackage;
    public Compartment(CompartmentSize size, Dimension dimension) {
        this.id= UUID.randomUUID().toString();
        this.size=size;
        this.dimension = dimension;
        this.status = CompartmentStatus.AVAILABLE;
    }

    public boolean canFitPackage(Package pkg) {
        if(status != CompartmentStatus.AVAILABLE) {
            return false;
        }
        return pkg.getDimension().fitsInside(this.dimension);
    }

    public void assignPackage(Package pkg, String accessCode) {
        this.currentPackage = pkg;
        this.status = CompartmentStatus.OCCUPIED;
        pkg.markDelivered(accessCode);
    }

    public boolean open(String code) {
        if(currentPackage == null) {
            return false;
        }
        if(!currentPackage.validateCode(code)) {
            return false;
        }
        currentPackage.markPickedUp();
        release();
        return true;
    }

    public void release() {
        this.currentPackage = null;
        this.status= CompartmentStatus.AVAILABLE;
    }

    public boolean isExpired() {
        if(currentPackage == null) {
            return false;
        }
        return currentPackage.isExpired();
    }

    public CompartmentStatus getStatus() {
        return status;
    }
}
