public class DuckSimulator {
    public static void main(String[] args) {
        Duck duck = new MallardDuck();
        duck.display();
        duck.makeSound();
        duck.performFly();
        duck.setFlyBehaviour(new FlyNoWay());
        duck.performFly(); // change at runtime
        duck.swim();

        System.out.println("-------------composition-duck-class-------------");

        CompositionDuck woodenDuck =
                new CompositionDuck(
                        "Wooden",
                        new FlyNoWay(),
                        new NoSound()
                );

        woodenDuck.performFly();
        woodenDuck.performQuack();
    }
}
