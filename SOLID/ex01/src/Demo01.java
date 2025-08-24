

public class Demo01 {
    public static void main(String[] args) {
        OrderService service = ServiceFactory.createOrderService();

        service.checkout("a@shop.com", 100.0);
        
    }
}
