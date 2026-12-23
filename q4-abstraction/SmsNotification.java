//  Richmond Azuntaaba
//  22475306
//  Question 4

public class SmsNotification extends Notification implements Schedulable {
    private String scheduledTime;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {return "SMS"; }

    @Override
    public void send() {
        markSent();
        System.out.printf("[SMS -> %s] %s%n", getRecipient(), getMessage());
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
    }

    @Override
    public String getScheduleTime() {
        return scheduledTime == null ? "Not scheduled" : scheduledTime;
    }
}