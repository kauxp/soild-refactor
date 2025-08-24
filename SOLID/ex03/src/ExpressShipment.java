public class ExpressShipment implements IShipment{
    public double calculateShippingCost(double weightKg) {
        return 80 + 8* weightKg;
    }
}
