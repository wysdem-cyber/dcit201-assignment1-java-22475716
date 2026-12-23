// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 4

public abstract class Notification {
    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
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

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message.length() > PREVIEW_LENGTH
                ? message.substring(0, PREVIEW_LENGTH) + "..."
                : message;
        return String.format("%s to %s: %s (cost: GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}
