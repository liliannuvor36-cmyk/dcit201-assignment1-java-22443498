// Name: Nuvor Lilian Makafui
// Student ID: 22443498
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
    NotificationService service = new NotificationService();
    service.add(new SmsNotification("0241234567", "Faculty notice: The examination timetable has been published. Please check the student portal for details."));
    service.add(new EmailNotification("student@example.com", "Your registration has been confirmed."));
    service.add(new PushNotification("tok_12345678", "A new notice is available in the student app."));
    service.add(new SmsNotification("12345", "This SMS has an invalid recipient."));
    service.add(new SmsNotification("0201234567", "This is a very long SMS message created to demonstrate that the system charges GHS 0.05 for every 160 characters or part of 160 characters. This message is intentionally longer than 160 characters."));
    double totalCost = service.sendAll();
    System.out.println("\nTotal Notification Cost: GHS " + totalCost);
    System.out.println("\nScheduling Notifications:");
    service.scheduleAll("2026-12-28 09:00");
    }
}
