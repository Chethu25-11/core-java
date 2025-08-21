// CarEngineRunner.java
public class CarEngineRunner {
    public static void main(String[] args) {

        // Create Car object
        Car car = new Car("Swift", 4, "Black", "Sunroof, GPS", "Petrol");

        // Create Engine object
        Engine engine = new Engine(1999, "Twin Turbo", "Toyota");

        // Set engine to the car
        car.setEngine(engine);

        // Print car details
        System.out.println("Car Details ===========");
        System.out.println("Name: " + car.getName());
        System.out.println("Color: " + car.getColor());
        System.out.println("Wheels: " + car.getWheels());

        // Get engine from the car and print details
        Engine carEngine = car.getEngine();
        System.out.println("\nCar Engine Details ===========");
        System.out.println("Name: " + carEngine.getName());
        System.out.println("Type: " + carEngine.getEngineType());
        System.out.println("CC: " + carEngine.getEngineCC());
    }
}
