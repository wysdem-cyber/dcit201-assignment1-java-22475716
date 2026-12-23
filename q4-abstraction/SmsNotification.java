// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 4

public class SmsNotification extends Notification implements Schedulable {
    private static final int SEGMENT_LENGTH = 160;
    private static final double COST_PER_SEGMENT = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // Every full or partial block of 160 characters is charged
        int segments = (getMessage().length() + SEGMENT_LENGTH - 1) / SEGMENT_LENGTH;
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
