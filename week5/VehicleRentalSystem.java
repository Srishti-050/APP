// Base class for all vehicles
class Vehicle {
    protected String name;
    protected int speed; // km/h
    protected int fuelCapacity; // liters

    public Vehicle(String name, int speed, int fuelCapacity) {
        this.name = name;
        this.speed = speed;
        this.fuelCapacity = fuelCapacity;
    }

    public void start() {
        System.out.println(name + " is starting.");
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Capacity: " + fuelCapacity + " liters");
    }
}

// Car class inherits Vehicle
class Car extends Vehicle {
    private int doors;

    public Car(String name, int speed, int fuelCapacity, int doors) {
        super(name, speed, fuelCapacity);
        this.doors = doors;
    }

    public void displayCarInfo() {
        displayInfo(); // inherited method
        System.out.println("Doors: " + doors);
    }
}

// Bike class inherits Vehicle
class Bike extends Vehicle {
    private boolean hasCarrier;

    public Bike(String name, int speed, int fuelCapacity, boolean hasCarrier) {
        super(name, speed, fuelCapacity);
        this.hasCarrier = hasCarrier;
    }

    public void displayBikeInfo() {
        displayInfo();
        System.out.println("Has Carrier: " + hasCarrier);
    }
}

// Truck class inherits Vehicle
class Truck extends Vehicle {
    private int loadCapacity; // in kg

    public Truck(String name, int speed, int fuelCapacity, int loadCapacity) {
        super(name, speed, fuelCapacity);
        this.loadCapacity = loadCapacity;
    }

    public void displayTruckInfo() {
        displayInfo();
        System.out.println("Load Capacity: " + loadCapacity + " kg");
    }
}

// Main class
public class VehicleRentalSystem {
    public static void main(String[] args) {
        Car car = new Car("Sedan", 180, 50, 4);
        Bike bike = new Bike("Mountain Bike", 60, 15, true);
        Truck truck = new Truck("Freight Truck", 120, 200, 5000);

        car.start();
        car.displayCarInfo();
        System.out.println();

        bike.start();
        bike.displayBikeInfo();
        System.out.println();

        truck.start();
        truck.displayTruckInfo();
    }
}
