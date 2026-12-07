public class EmailNotification implements NotificationService {
    @Override
    public void sendEmail(String message) {
        System.out.println("EMAIL: " + message);
    }
}
