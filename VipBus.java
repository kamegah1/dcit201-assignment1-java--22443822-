// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double distance) {
        return super.calculateFare(distance) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}

class IntercityBus {
    private final String registrationNumber;
    private final int capacity;
    private final double baseFare;
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
        this.company = company;
    }

    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber + " | Capacity: " + capacity
                + " | Base fare: " + baseFare + " | Company: " + company;
    }
}

