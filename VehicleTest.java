// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new VipBus("GT-3456-25", 32, 40.00, "VIP Jeoun", true)
        };

        double tripDistance = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | Fare (20 km): GHS %.2f%n", v.getDetails(), v.calculateFare(tripDistance));
        }
    }
}

abstract class Vehicle {
    protected String route;
    protected int capacity;
    protected double farePerSeat;

    public Vehicle(String route, int capacity, double farePerSeat) {
        this.route = route;
        this.capacity = capacity;
        this.farePerSeat = farePerSeat;
    }

    public abstract double calculateFare(double tripDistance);

    public abstract String getDetails();
}

class Trotro extends Vehicle {
    private String plateNumber;

    public Trotro(String plateNumber, int capacity, double farePerSeat, String route) {
        super(route, capacity, farePerSeat);
        this.plateNumber = plateNumber;
    }

    @Override
    public double calculateFare(double tripDistance) {
        return farePerSeat * tripDistance;
    }

    @Override
    public String getDetails() {
        return "Trotro [" + plateNumber + "] | Seats: " + capacity
                + " | Route: " + route;
    }
}

class Taxi extends Vehicle {
    private String plateNumber;
    private double farePerKm;
    private boolean shared;

    public Taxi(String plateNumber, double farePerKm, boolean shared) {
        super("Taxi", 4, farePerKm);
        this.plateNumber = plateNumber;
        this.farePerKm = farePerKm;
        this.shared = shared;
    }

    @Override
    public double calculateFare(double tripDistance) {
        return farePerKm * tripDistance;
    }

    @Override
    public String getDetails() {
        return "Taxi [" + plateNumber + "] | Shared: "
                + (shared ? "Yes" : "No");
    }
}

class VipBus extends Vehicle {
    private String plateNumber;
    private int capacity;
    private double farePerSeat;
    private String route;
    private boolean airConditioned;

    public VipBus(String plateNumber, int capacity, double farePerSeat,
                  String route, boolean airConditioned) {
        super(route, capacity, farePerSeat);
        this.plateNumber = plateNumber;
        this.capacity = capacity;
        this.farePerSeat = farePerSeat;
        this.route = route;
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double tripDistance) {
        return farePerSeat * tripDistance;
    }

    @Override
    public String getDetails() {
        return "VIP Bus [" + plateNumber + "] | Seats: " + capacity
                + " | Route: " + route
                + " | Air-conditioned: " + (airConditioned ? "Yes" : "No");
    }
}

