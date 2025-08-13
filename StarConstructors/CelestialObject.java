public class CelestialObject {
    public String name = "Soleil";
    public double x;
    public double y;
    public double z;

    public CelestialObject() {
    }

    public CelestialObject(String name, double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.name = name;
    }
}
