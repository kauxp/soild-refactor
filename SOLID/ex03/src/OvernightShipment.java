public class OvernightShipment implements IShipment {
    public double calculateShippingCost(double weightKg) {
        return 120 + 10* weightKg;
    }
    
}
