// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, this is a reminder that your DCIT 201 Assignment 1 submission deadline is approaching. Please make sure your public GitHub repository is accessible and your ZIP file is uploaded to Sakai before the deadline.";

        service.add(new SmsNotification("0241234567", "Class starts at 8:00 AM tomorrow."));
        service.add(new SmsNotification("0551234567", longMessage));
        service.add(new EmailNotification("student@ug.edu.gh", "Your exam timetable has been published on Sakai."));
        service.add(new PushNotification("tok_abc1234567", "New assignment posted in DCIT 201."));
        service.add(new EmailNotification("invalid-email", "This message should fail validation."));

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-20 09:00");
    }
}

// Kept in this file so NotificationTest can compile without a separate service source file.
class NotificationService {
    private final java.util.List<Object> notifications = new java.util.ArrayList<>();

    public void add(Object notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Object notification : notifications) {
            Object result = invokeIfPresent(notification, "send");
            totalCost += result instanceof Number
                    ? ((Number) result).doubleValue()
                    : numericResult(notification, "getCost", "calculateCost");
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Object notification : notifications) {
            invokeIfPresent(notification, "schedule", new Class<?>[]{String.class}, dateTime);
        }
    }

    private static double numericResult(Object target, String... methodNames) {
        for (String name : methodNames) {
            Object result = invokeIfPresent(target, name);
            if (result instanceof Number) {
                return ((Number) result).doubleValue();
            }
        }
        return 0.0;
    }

    private static Object invokeIfPresent(Object target, String name) {
        return invokeIfPresent(target, name, new Class<?>[0]);
    }

    private static Object invokeIfPresent(Object target, String name, Class<?>[] parameterTypes,
                                          Object... arguments) {
        try {
            return target.getClass().getMethod(name, parameterTypes).invoke(target, arguments);
        } catch (NoSuchMethodException e) {
            return null;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Notification operation failed: " + name, e);
        }
    }
}

class EmailNotification {
    private final String emailAddress;
    private final String message;

    public EmailNotification(String emailAddress, String message) {
        this.emailAddress = emailAddress;
        this.message = message;
    }

    public double send() {
        if (emailAddress == null || !emailAddress.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            System.out.println("Invalid email address: " + emailAddress);
            return 0.0;
        }
        System.out.println("Email sent to " + emailAddress + ": " + message);
        return 0.0;
    }

    public void schedule(String dateTime) {
        System.out.println("Email to " + emailAddress + " scheduled for " + dateTime);
    }
}

class SmsNotification {
    private final String phoneNumber;
    private final String message;

    public SmsNotification(String phoneNumber, String message) {
        this.phoneNumber = phoneNumber;
        this.message = message;
    }

    public double send() {
        System.out.println("SMS sent to " + phoneNumber + ": " + message);
        return 0.0;
    }

    public void schedule(String dateTime) {
        System.out.println("SMS to " + phoneNumber + " scheduled for " + dateTime);
    }
}

class PushNotification {
    private final String token;
    private final String message;

    public PushNotification(String token, String message) {
        this.token = token;
        this.message = message;
    }

    public double send() {
        System.out.println("Push notification sent to " + token + ": " + message);
        return 0.0;
    }

    public void schedule(String dateTime) {
        System.out.println("Push notification to " + token + " scheduled for " + dateTime);
    }
}

