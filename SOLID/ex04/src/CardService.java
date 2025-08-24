public class CardService implements IPaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("Charged card: " + amount);
    }
}
