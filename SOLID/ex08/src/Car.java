public class Car implements Vehicle , EnginePowered {

    @Override
    public void move() {
        System.out.println("Car is moving");
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }
    
}
