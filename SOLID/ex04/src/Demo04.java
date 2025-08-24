
public class Demo04 {
    public static void main(String[] args) {
        Payment payment = new Payment(new UpiService(), 499);
        payment.pay();    
    }
}
