package grupp8djurhem;

public class Dog extends Animal {

    public Dog() {

    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public String say() {
        return "Woof!";
    }

    @Override
    public String run() {
        return "Dog can run";
    }

    @Override
    public String toString() {
        return "Dog has: " + getName() + " Dog has: " + getAge();
    }
}