public class Animal {
    private int id;
    private static int idGen = 0;
    private String name;
    private int age;

    public Animal() {
        id = idGen++;
    }

    public Animal(String name, int age) {
        this();
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void eat() {
        System.out.println("Unknown animal is eating");
    }

    public void sleep() {
        System.out.println("Unknown animal is sleeping");
    }

    public void makeSound() {
        System.out.println("Unknown animal is making unknown sound");
    }
}
