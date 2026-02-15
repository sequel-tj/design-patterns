public class WoodenDuck extends Duck {

    public WoodenDuck() {
        flyBehaviour = new FlyNoWay();
        quackBehaviour = new NoSound();
    }

    @Override
    public void display() {
        System.out.println("I'm wooden duck.");
    }
}
