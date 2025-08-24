public class OrderService {
    private final IOrderCalculator calculator;
    private final NotificationService notificationService;;
    private final IOrderRepository repository;
    public OrderService(IOrderCalculator calculator, NotificationService notificationService, IOrderRepository repository) {
        this.calculator = calculator;
        this.notificationService = notificationService;
        this.repository = repository;
    }
    void checkout(String customerEmail, double subtotal) {
        double total = calculator.totalWithTax(subtotal);
        notificationService.notify(customerEmail, "Thanks! Your total is " + total);
        repository.save();
    }
}