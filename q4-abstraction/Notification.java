// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    // final: no subclass can change how a notice is formatted and sent.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient '" + recipient + "'";
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("SENT [%s] to %s: \"%s\" (cost GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}
