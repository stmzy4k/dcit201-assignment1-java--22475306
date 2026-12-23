//  Richmond Azuntaaba
//  22475306
//  Question 4

public class PushNotification extends Notification {
    private final String deviceToken;

    public PushNotification(String recipient, String deviceToken, String message)  {
        super(recipient, message);
        this.deviceToken = deviceToken;
    }

    @Override
    public String getChannel() { return "Push"; }

    @Override
    public void send() {
        markSent();
        System.out.printf("[Push -> %s (%s)] %s%n", getRecipient(), deviceToken, getMessage());
        
    }
}