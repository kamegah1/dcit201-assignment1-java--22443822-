// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 3: Polymorphism


public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public double calculatePay() {
        return STIPEND;
    }
}

