public class UpiService implements IPaymentService {
    @Override
    public void processPayment(double amount) {
        System.out.println("Paid via UPI: " + amount);
    }
    
}
