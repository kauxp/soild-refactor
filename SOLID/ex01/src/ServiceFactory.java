public class ServiceFactory {
    public static OrderService createOrderService() {
        Inotifier notifier = new EmailClient();  
        NotificationService notificationService = new NotificationService(notifier);

        IOrderRepository repository = new OrderRepository();
        IOrderCalculator calculator = new TaxCalculator(0.18);

        return new OrderService(calculator, notificationService, repository);
    }
}
