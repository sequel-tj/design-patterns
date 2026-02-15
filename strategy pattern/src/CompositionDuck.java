public class CompositionDuck {

    private FlyBehaviour flyBehaviour;
    private QuackBehaviour quackBehaviour;
    private String type;

    public CompositionDuck(String type,
                FlyBehaviour flyBehaviour,
                QuackBehaviour quackBehaviour) {
        this.type = type;
        this.flyBehaviour = flyBehaviour;
        this.quackBehaviour = quackBehaviour;
    }

    public void performFly() {
        flyBehaviour.fly();
    }

    public void performQuack() {
        quackBehaviour.quack();
    }

    public void setflyBehaviour(FlyBehaviour flyBehaviour) {
        this.flyBehaviour = flyBehaviour;
    }

    public void setquackBehaviour(QuackBehaviour quackBehaviour) {
        this.quackBehaviour = quackBehaviour;
    }

    public void swim() {
        System.out.println("All ducks swim.");
    }

    public void display() {
        System.out.println("I'm a " + type + " duck");
    }
}
