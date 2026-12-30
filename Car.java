public class Car {
    private final Engine engine; // Composition
    private Driver driver;       // Aggregation

    public Car(Engine engine) {
        this.engine = engine;
    }

    public Engine getEngine() {
        return engine;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void move() {
        engine.start();
        if (driver != null) {
            System.out.println(driver.getName() + " is driving the car.");
        } else {
            System.out.println("The car is moving without a driver.");
        }
    }
}
