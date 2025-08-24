class Aviary implements Flyable{
    public void release(){ 
        fly();
        System.out.println("Released"); }

    @Override
    public void fly() {
        System.out.println("Flap!"); 
    }
}