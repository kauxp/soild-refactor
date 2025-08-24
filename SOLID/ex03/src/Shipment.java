public class Shipment {
    IShipment shipment;
    double weightKg;

    Shipment(IShipment shipment, double weightKg) {
        this.shipment = shipment;
        this.weightKg = weightKg;
    }

    double cost() {
        return shipment.calculateShippingCost(weightKg);
    }
}