public class NotificationService {
    private Inotifier notifier;

    public NotificationService(Inotifier notifier) {
        this.notifier = notifier;
    }

    public void notify(String to, String body) {
        notifier.send(to, body);
    }
}