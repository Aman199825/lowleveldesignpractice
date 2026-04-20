package lockerservice;

import java.time.LocalDateTime;
import java.util.UUID;

public class Package {
    private final String id;
    private final Dimension dimension;
    private PackageStatus status;
    private String accessCode;
    private LocalDateTime deliveryTime;
    public Package(Dimension dimension) {
        this.id= UUID.randomUUID().toString();
        this.dimension = dimension;
        this.status = PackageStatus.CREATED;
    }

    public Dimension getDimension() {
        return dimension;
    }

    public void markDelivered(String code) {
        this.status = PackageStatus.DELIVERED;
        this.accessCode = code;
        this.deliveryTime = LocalDateTime.now();
    }

    public boolean validateCode(String code) {
        return accessCode!=null && accessCode.equals(code);
    }

    public void markPickedUp() {
        this.status = PackageStatus.PICKED_UP;
    }

    public boolean isExpired() {
        if(deliveryTime == null) {
            return false;
        }
        return deliveryTime.plusDays(3).isBefore(LocalDateTime.now());
    }

    public String getId() {
        return id;
    }
}
