// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

class Vehicle {
    protected String registrationNumber;
    protected int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Base Fare: " + baseFare;
    }

    public double calculateFare(double distance) {
        return baseFare * distance;
    }
}

public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public double calculateFare(double distance) {
        return baseFare + 0.80 * distance;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}


