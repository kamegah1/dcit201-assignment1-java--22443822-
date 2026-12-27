// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 3: Polymorphism


public class PayrollTest {
    static abstract class Employee {
        private final String name;
        private final String id;

        Employee(String name, String id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        public abstract double calculatePay();

        @Override
        public String toString() {
            return getClass().getSimpleName() + " [" + id + "]: " + name
                    + " - GHS " + String.format("%.2f", calculatePay());
        }
    }

    static class SalariedEmployee extends Employee {
        private final double salary;

        SalariedEmployee(String name, String id, double salary) {
            super(name, id);
            this.salary = salary;
        }

        @Override
        public double calculatePay() {
            return salary;
        }
    }

    static class HourlyEmployee extends Employee {
        private final double hours;
        private final double hourlyRate;

        HourlyEmployee(String name, String id, double hours, double hourlyRate) {
            super(name, id);
            this.hours = hours;
            this.hourlyRate = hourlyRate;
        }

        @Override
        public double calculatePay() {
            return hours * hourlyRate;
        }
    }

    static class CommissionEmployee extends Employee {
        private final double baseSalary;
        private final double sales;
        private final double commissionRate;

        CommissionEmployee(String name, String id, double baseSalary,
                           double sales, double commissionRate) {
            super(name, id);
            this.baseSalary = baseSalary;
            this.sales = sales;
            this.commissionRate = commissionRate;
        }

        @Override
        public double calculatePay() {
            return baseSalary + (sales * commissionRate);
        }
    }

    static class Intern extends Employee {
        Intern(String name, String id) {
            super(name, id);
        }

        @Override
        public double calculatePay() {
            return 0.00;
        }
    }

    static class Payroll {
        static double totalPayroll(Employee[] staff) {
            double total = 0.0;
            for (Employee employee : staff) {
                total += employee.calculatePay();
            }
            return total;
        }

        static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10.0);
        }

        static double calculateBonus(Employee employee, double percent) {
            return employee.calculatePay() * percent / 100.0;
        }

        static void describe(Employee employee) {
            System.out.printf("%s: %s%n", employee.getClass().getSimpleName(), employee);
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new SalariedEmployee("Dr. Kwame Osei", "ST001", 8500.00),
            new HourlyEmployee("Abena Serwaa", "ST002", 40.00, 175.0),
            new CommissionEmployee("Yaw Manu", "ST003", 3000.00, 25000.00, 0.08),
            new Intern("Efua Darko", "ST004")
        };

        System.out.println("=== Staff Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Examples (for " + staff[0].getName() + ") ===");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n=== Staff Descriptions ===");
        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}

