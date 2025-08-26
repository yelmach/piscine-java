public class DriverFactory {
    public static Driver getDriver(String type) {
        switch (type) {
            case "Car":
                return new CarDriver();
            default:
                return new PlaneDriver();
        }
    }
}