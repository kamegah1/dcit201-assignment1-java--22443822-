// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 3: Polymorphism


abstract class Employee {
    private String name;
    private String staffId;
    private double baseSalary;

    public Employee(String name, String staffId, double baseSalary) {
        this.name = name;
        this.staffId = staffId;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculatePay();

    public abstract String getRole();
}

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double regularPay = 160 * hourlyRate;
        double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;
        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
