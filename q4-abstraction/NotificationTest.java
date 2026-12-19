// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longText = "Dear student, the end of semester examinations timetable has been released. "
                + "Please check the faculty notice board and the student portal for your venue and time. "
                + "Remember to bring your student ID card to every paper. Late arrivals will not be given extra time.";

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday at 8am."));
        service.add(new SmsNotification("0551112222", longText));
        service.add(new SmsNotification("12345", "This SMS has an invalid number."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your lab marks are now available."));
        service.add(new EmailNotification("not-an-email", "This email address is invalid."));
        service.add(new PushNotification("tok_abcdef123456", "Quiz tomorrow in the main lab."));
        service.add(new PushNotification("tok_short", "Token too short."));

        System.out.println("SMS long message length: " + longText.length() + " characters\n");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n%n", total);
        service.scheduleAll("2026-12-21 08:00");
    }
}
