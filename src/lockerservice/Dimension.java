package lockerservice;

public class Dimension {
    private final double length;
    private final double width;
    private final double height;

    public Dimension(double length, double width, double height) {
        this.length=length;
        this.width=width;
        this.height=height;
    }

    public boolean fitsInside(Dimension other) {
        return this.length <=other.length && this.width<=other.width && this.height<=other.height;
    }
}
