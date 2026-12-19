// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int at = r.indexOf('@');
        return at > 0 && r.indexOf('.', at) > at;
    }

    @Override
    public double getCost() { return 0.0; }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
