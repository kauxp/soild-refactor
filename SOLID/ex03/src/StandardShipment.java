public class StandardShipment implements IShipment{
    public double calculateShippingCost(double weightKg){
        return 50 + 5 * weightKg;
    }
}
