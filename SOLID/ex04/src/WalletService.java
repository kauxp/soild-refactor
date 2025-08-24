public class WalletService implements IPaymentService{

    @Override
    public void processPayment(double amount) {
        System.out.println("Wallet debit: " + amount);
    }
    
}
