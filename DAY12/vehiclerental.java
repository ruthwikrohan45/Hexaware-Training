
enum VehicleType {
    CAR(2000),
    BIKE(500),
    VAN(3000);

    private int dailyRate;

    VehicleType(int dailyRate) {
        this.dailyRate = dailyRate;
    }

    public int getDailyRate() {
        return dailyRate;
    }
}

// Task 1: Abstract Class

abstract class Vehicle {

    private String registrationNumber;
    private VehicleType type;

    Vehicle(String registrationNumber, VehicleType type) {

        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Registration Number");
        }

        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public int getDailyRate() {
        return type.getDailyRate();
    }

    abstract double lateFee(int days);
}

// Task 2 and Task 4: Car Class

interface Insurable {
    void insuranceDetails();
}

class Car extends Vehicle implements Insurable {

    private String model;

    Car(String registrationNumber, String model) {
        super(registrationNumber, VehicleType.CAR);
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    @Override
    double lateFee(int days) {
        return days * 200;
    }

    @Override
    public void insuranceDetails() {
        System.out.println("Car Insurance: Available");
    }
}

// Bike Class

class Bike extends Vehicle {

    private String brand;

    Bike(String registrationNumber, String brand) {
        super(registrationNumber, VehicleType.BIKE);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    double lateFee(int days) {
        return days * 100;
    }
}

// Van Class

class Van extends Vehicle implements Insurable {

    private int capacity;

    Van(String registrationNumber, int capacity) {
        super(registrationNumber, VehicleType.VAN);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    double lateFee(int days) {
        return days * 300;
    }

    @Override
    public void insuranceDetails() {
        System.out.println("Van Insurance: Available");
    }
}

// Customer Class

class Customer {

    private String name;

    Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Task 3: Composition (HAS-A)

class Rental {

    private Vehicle vehicle;
    private Customer customer;
    private int daysUsed;

    Rental(Vehicle vehicle, Customer customer, int daysUsed) {

        this.vehicle = vehicle;
        this.customer = customer;
        this.daysUsed = daysUsed;
    }

    public double getRentalAmount() {
        return vehicle.getDailyRate() * daysUsed;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDaysUsed() {
        return daysUsed;
    }
}

// Task 5: Separate Billing Class

class BillingService {

    public void generateBill(Rental rental) {

        System.out.println("Rental Amount: " + rental.getRentalAmount());
    }
}

// Task 5: Separate Printing Class

class VehiclePrinter {

    public void printVehicle(Vehicle vehicle) {

        System.out.println("Vehicle Type: " + vehicle.getType());
        System.out.println("Registration Number: " +
                vehicle.getRegistrationNumber());
        System.out.println("Daily Rate: " + vehicle.getDailyRate());
    }
}

// Main Class

public class Main {

    public static void main(String[] args) {

        Car car = new Car("TN01AB1234", "Honda City");

        Bike bike = new Bike("TN02CD5678", "Yamaha");

        Van van = new Van("TN03EF9012", 12);

        Customer customer = new Customer("Rahul");

        Rental rental = new Rental(car, customer, 5);

        System.out.println("CUSTOMER DETAILS");
        System.out.println("Name: " + rental.getCustomer().getName());

        System.out.println("\nVEHICLE DETAILS");

        VehiclePrinter printer = new VehiclePrinter();
        printer.printVehicle(car);

        System.out.println("\nRENTAL DETAILS");

        System.out.println("Days Used: " + rental.getDaysUsed());

        BillingService billing = new BillingService();
        billing.generateBill(rental);

        System.out.println("\nLATE FEE");
        System.out.println("Car Late Fee for 2 Days: " + car.lateFee(2));
        System.out.println("Bike Late Fee for 2 Days: " + bike.lateFee(2));
        System.out.println("Van Late Fee for 2 Days: " + van.lateFee(2));

        System.out.println("\nINSURANCE DETAILS");

        car.insuranceDetails();
        van.insuranceDetails();
    }
}
