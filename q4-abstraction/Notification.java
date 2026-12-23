// Richmond Azuntaaba
// 22475306
// Question 4

public abstract class Notification {
    private final String recipient;
    private final String message;
    private boolean sent;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
        this.sent = false;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public boolean isSent() { return sent; }
    protected void markSent() { this.sent = true; }
    
    public abstract String getChannel();
    public abstract void send(); 
}
