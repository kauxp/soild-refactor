public class SqlOrderRepository implements OrderRepo{
    public void save(String id) {
        System.out.println("Order with ID " + id + " stored in SQL database.");
    }
}
