// Richmond Azuntaaba
// 22475306
// Question 4


import java.util.List;

public class NotificationTest {
    public static void main(String[] args) {
        SmsNotification sms = new SmsNotification("+233504779845", "Lab reminder at 2 PM.");
        EmailNotification email = new EmailNotification(" student@ug.edu.gh", "DCIT 201", "Assignment open.");
        PushNotification push = new PushNotification("Rose", "fwae_21", "New list done.");

        NotificationService service = new NotificationService();
        service.scheduleAll(List.of(sms, email), "2026-12-23 14:20");

        System.out.println("=== Dispatching ===");
        service.dispatchAll(List.of(sms, email, push));

        System.out.println("\n=== Status ===");
        System.out.println("SMS sent: " + sms.isSent() + " | Scheduled: " + sms.getScheduleTime());
        System.out.println("Email sent: " + email.isSent() + " | Scheduled: " + email.getScheduleTime());
        System.out.println("Push sent: " + push.isSent());

    }
}