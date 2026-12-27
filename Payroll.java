// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 3: Polymorphism


public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            System.out.printf("%s worked %.1f hours.%n", h.getName(), h.getHoursWorked());
        } else {
            System.out.printf("%s is an employee.%n", e.getName());
        }
    }
}
