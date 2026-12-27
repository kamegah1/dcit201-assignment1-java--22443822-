// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

public class Vehicle {
    public static final double RATE_PER_KM = 0.5; // Rate per kilometer
    
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double distance) {
        return baseFare + (distance * RATE_PER_KM);
    }

    public String getDetails() {
        return "Registration Number: " + registrationNumber + ", Capacity: " + capacity;
    }
}
