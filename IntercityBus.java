// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

public class IntercityBus extends Vehicle {
    private String registrationNumber;
    private int capacity;
    private String company;
    private double baseFare;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    @Override
    public String getDetails() {
        return "Registration Number: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Company: " + company;
    }
}
