// Name: <Ambrose Amegah> | Student ID: <22443822> | Question 4: Abstraction

interface Schedulable {
    String schedule(String dateTime);
}

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("^0\\d{9}$");
    }

    @Override
    public double getCost() {
        int chunks = (int) Math.ceil(getMessage().length() / 160.0);
        return Math.max(1, chunks) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "[SMS] Scheduled for " + dateTime + " to " + getRecipient();
    }
}

abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public char[] send() {
        return getMessage().toCharArray();
    }
}

