public class challenge_11_1 {

    public static void main(String[] args) {
        Car car = new Car("2022 Blue Ferrari 296 GTS");
        runRace(car);

        Car ferrari = new FuelPoweredCar("2022 Blue Ferrari 296 GTS", 15.4, 6);
        runRace(ferrari);

        Car tesla = new ElectricCar("2022 Red Tesla Model 3", 568, 75);
        runRace(tesla);

        Car ferrariHybrid = new HybridCar("2022 Black Ferrari SF90 Stradale", 16, 8, 8);
        runRace(ferrariHybrid);

        System.out.println("\n--- Array Loop ---");
        Car[] cars = {ferrari, tesla, ferrariHybrid};
        for (Car c : cars) {
            c.startEngine();
            c.drive();
            System.out.println("------------------");
        }
    }

    public static void runRace(Car car) {
        car.startEngine();
        car.drive();
    }
}

class Car {
    private String description;

    public Car(String description) {
        this.description = description;
    }

    public void startEngine() {
        System.out.println("Car -> startEngine for: " + description);
    }

    public void drive() {
        System.out.println("Car -> driving " + description + ", type is " + getClass().getSimpleName());
        runEngine();
    }

    protected void runEngine() {
        System.out.println("Car -> runEngine");
    }
}

class FuelPoweredCar extends Car {
    private double avgKmPerLitre;
    private int cylinders;

    public FuelPoweredCar(String description, double avgKmPerLitre, int cylinders) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
    }

    @Override
    public void startEngine() {
        System.out.printf("FuelPoweredCar -> all %d cylinders are fired up, ready!%n", cylinders);
    }

    @Override
    protected void runEngine() {
        System.out.printf("FuelPoweredCar -> usage exceeds the average: %.2f%n", avgKmPerLitre);
    }
}

class ElectricCar extends Car {
    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String description, double avgKmPerCharge, int batterySize) {
        super(description);
        this.avgKmPerCharge = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
        System.out.printf("ElectricCar -> switch %d kWh battery on, Ready!%n", batterySize);
    }

    @Override
    protected void runEngine() {
        System.out.printf("ElectricCar -> usage under the average: %.2f%n", avgKmPerCharge);
    }
}

class HybridCar extends Car {
    private double avgKmPerLitre;
    private int batterySize;
    private int cylinders;

    public HybridCar(String description, double avgKmPerLitre, int cylinders, int batterySize) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
        System.out.printf("HybridCar -> %d cylinders and %d kWh battery are ready!%n", cylinders, batterySize);
    }

    @Override
    protected void runEngine() {
        System.out.printf("HybridCar -> usage below the average: %.2f%n", avgKmPerLitre);
    }
}