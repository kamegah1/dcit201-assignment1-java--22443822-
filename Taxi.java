// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;
    private String registration;
    private double baseFare;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.registration = reg;
        this.baseFare = baseFare;
        this.airConditioned = airConditioned;
    }

    public double calculateFare(double distance) {
        double fare = baseFare * distance;
        if (airConditioned) {
            return fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return "Taxi | Reg: " + registration + " | Seats: 4 | Base Fare: " + baseFare
                + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
