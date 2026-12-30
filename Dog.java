public class Dog extends Mammal {
    private String breed;
    private String color;

    public Dog() {
        super();
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    public Dog(String breed, String color) {
        this.breed = breed;
        this.color = color;
    }

    public String getBreed() {
        return breed;
    }

    public String getColor() {
        return color;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void doSomething() {
        System.out.println("Dog does something");
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating a meat");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping");
    }
}
