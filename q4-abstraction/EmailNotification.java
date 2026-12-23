// Richmond Azuntaaba
// 22475306
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    private final String subject;
    private String scheduledTime;

    public EmailNotification(String recipient, String subject, String message) {
        super(recipient, message);
        this.subject = subject;
    }

    @Override
    public String getChannel() {return "Email"; }

    @Override
    public void send() {
        markSent();
        System.out.printf("[Email -> %s | %s] %s%n", getRecipient(), subject, getMessage());

    }

    @Override
    public String getScheduleTime() {
        return scheduledTime == null ? "Not scheduled" : scheduledTime;
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
    }
}