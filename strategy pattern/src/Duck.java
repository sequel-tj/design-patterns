/*
    class Duck {
        void quack() {}
        void fly() {}
        void swim() {}
        void display() {}
    }

    instead of inheriting we have encapsulated the changing behaviour
    here all duck cannot make quack and fly (like rubber-duck)
    so we can have abstract classes for different behaviour
*/

public abstract class Duck {
    FlyBehaviour flyBehaviour;
    QuackBehaviour quackBehaviour;

    public void performFly() {
        flyBehaviour.fly();
    }

    public void setFlyBehaviour(FlyBehaviour fb) {
        flyBehaviour = fb;
    }

    public void makeSound() {
        quackBehaviour.quack();
    }

    public void setQuackBehaviour(QuackBehaviour qb) {
        this.quackBehaviour = qb;
    }

    public void swim() {
        System.out.println("All ducks float.");
    }

    public abstract void display();
}
