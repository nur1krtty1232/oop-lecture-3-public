public class Mammal extends Animal {
    private int bodyTemperature;

    public Mammal() {
        super();
    }

    public Mammal(String name, int age) {
        super(name, age);
    }

    public Mammal(int bodyTemperature) {
        this();
        this.bodyTemperature = bodyTemperature;
    }

    public int getBodyTemperature() {
        return bodyTemperature;
    }

    public void setBodyTemperature(int bodyTemperature) {
        this.bodyTemperature = bodyTemperature;
    }

    public void drink() {
        System.out.println("Unknown mammal drinks milk");
    }

    @Override
    public String toString() {
        return super.toString() + "Mammal{" +
                "bodyTemperature=" + bodyTemperature +
                '}';
    }
}
