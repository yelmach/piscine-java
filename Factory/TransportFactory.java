public class TransportFactory {
    public static Transport getTransport(String type) {
        switch (type) {
            case "Car":
                return new Car();
            default:
                return new Plane();
        }
    }
}