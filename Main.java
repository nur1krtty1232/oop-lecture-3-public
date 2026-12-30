import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Inheritance (Animal -> Mammal -> Dog / Cat)
        System.out.println("=== Inheritance Example ===");
        Animal animal = new Animal();
        Mammal mammal = new Mammal();
        Dog dog = new Dog();
        Cat cat = new Cat();

        dog.setName("Rex");
        dog.setAge(6);
        dog.setBodyTemperature(23);
        dog.setBreed("german shepherd");
        dog.setColor("white");

        System.out.println(dog.getId() + " " + dog.getName() + " "
                + dog.getAge() + " " + dog.getBodyTemperature()
                + " " + dog.getBreed() + " " + dog.getColor());

        dog.eat();
        dog.drink();
        dog.makeSound();
        dog.doSomething();
        dog.sleep();

        cat.setName("Barsik");
        cat.setAge(5);
        cat.setBodyTemperature(30);
        cat.setBreed("British cat");
        cat.setColor("Black");

        System.out.println(cat.getId() + " " + cat.getName() + " "
                + cat.getAge() + " " + cat.getBodyTemperature()
                + " " + cat.getBreed() + " " + cat.getColor());

        cat.eat();
        cat.drink();
        cat.makeSound();
        cat.sleep();

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(animal);
        animals.add(mammal);
        animals.add(dog);
        animals.add(cat);

        // 2. Composition (Car owns Engine) & Aggregation (Car has Driver)
        System.out.println("\n=== Composition & Aggregation Example ===");
        Engine engine = new Engine("V6");
        Driver driver = new Driver("Alex");

        Car car = new Car(engine);
        car.setDriver(driver);
        car.move();
    }
}
