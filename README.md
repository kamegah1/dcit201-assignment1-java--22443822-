# DCIT 201: Assignment 1 - Object-Oriented Programming in Java

- **Full Name:** <Amegah Ambrose Klenam>
- **Student ID:** <22443822>
- **Repository:** https://github.com/<kamegah1>/dcit201-assignment1-java-<22443822>

## How to Run Each Question

Navigate into each folder, compile, and run:

```bash
# Question 1
cd q1-encapsulation && javac *.java && java WalletTest
MoMoWallet has no setBalance() and no getPin() to protect sensitive internal state and enforce business rules. Every change to balance must go through deposit(), withdraw(), or transfer(), which validate positive amounts, PIN correctness, available funds, and the daily limit. Omitting getPin() ensures the PIN cannot be read or leaked outside the class. If balance were public, any external code could set it to a negative value, add free money without depositing, or bypass the daily withdrawal limit and transaction counter.

# Question 2
cd ../q2-inheritance && javac *.java && java VehicleTest
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


# Question 3
cd ../q3-polymorphism && javac *.java && java PayrollTest
Compile-time polymorphism (method overloading): The two calculateBonus() methods in Payroll (calculateBonus(Employee e) and calculateBonus(Employee e, double percent)). The compiler decides which one to call based on the argument list.
Run-time polymorphism (method overriding / dynamic dispatch): Calling calculatePay() and getRole() on elements of the Employee[] array, including inside Employee.toString() and Payroll.totalPayroll().

Even though the array type is Employee[], Java looks at the actual runtime type of each object (e.g., HourlyEmployee, CommissionEmployee, Intern) when invoking overridden methods, so each employee prints its own role and calculated pay.

# Question 4
cd ../q4-abstraction && javac *.java && java NotificationTest
NotificationTest.java:XX: error: Notification is abstract; cannot be instantiated
This occurs because Notification is an abstract class with incomplete behavior (abstract methods) that must be implemented by a concrete subclass.

Notification is an abstract class because all notifications share common state (recipient, message), a constructor, and a shared concrete workflow (send()). Schedulable is an interface because scheduling is a capability that only some notifications support (SmsNotification and EmailNotification, but not PushNotification), and unrelated classes could also implement it in the future.


AI TOOL USAGE
I used AI to explain concepts and review my code structure.
