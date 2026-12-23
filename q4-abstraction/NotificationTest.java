// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        // 170 characters, so this one is charged twice
        service.add(new SmsNotification("0557654321", "Reminder: ".repeat(17)));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your examination timetable has been published on Sakai."));
        service.add(new EmailNotification("student.ug@edu", "No dot after the @ sign."));
        service.add(new PushNotification("tok_a1b2c3d4", "New grade posted."));
        service.add(new PushNotification("tok_123", "This token is too short."));

        System.out.println("--- Sending ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-11 08:00");
    }
}
