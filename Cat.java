public class Cat extends Mammal {
    private String color;
    private String breed;

    public Cat() {
        super();
    }

    public Cat(String name, int age, int bodyTemperature) {
        super(name, age);
        super.setBodyTemperature(bodyTemperature);
    }

    public Cat(String color, String breed) {
        this.color = color;
        this.breed = breed;
    }

    public String getColor() {
        return color;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void eat() {
        System.out.println("Cat eats mice");
    }

    @Override
    public void makeSound() {
        System.out.println("Meow-meow");
    }

    @Override
    public void sleep() {
        System.out.println("Cat sleeps");
    }
}
