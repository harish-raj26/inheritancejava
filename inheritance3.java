
class Vehicle {
    int regNo;
    String brand;
    double rent;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle default constructor");
        regNo = 0;
        brand = "Unknown";
        rent = 0;
    }

    // Parameterized constructor
    Vehicle(int regNo, String brand, double rent) {
        System.out.println("Vehicle parameterized constructor");
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car default constructor");
        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    Car(int regNo, String brand, double rent, int seats, boolean ac) {
        super(regNo, brand, rent);
        System.out.println("Car parameterized constructor");
        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c.regNo, c.brand, c.rent);
        System.out.println("Car copy constructor");
        this.seats = c.seats;
        this.ac = c.ac;
    }

    // Calculate rent
    void calculateRent(int days) {
        double total = rent * days;

        if (ac == true) {
            total = total + (total * 10 / 100);
        }

        System.out.println("Total Rent: " + total);
    }

    // Display details
    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class inheritance3{
    public static void main(String[] args) {

        // Fully specified car
        System.out.println("\nFull Details:");
        Car c1 = new Car(101, "Toyota", 2000, 5, true);

        // Placeholder car
        System.out.println("\nPlaceholder:");
        Car c2 = new Car();

        // Copy of existing car
        System.out.println("\nCopied Car:");
        Car c3 = new Car(c1);

        System.out.println("\nCar Details:");
        c1.display();

        System.out.println("\nRental Calculation:");
        c1.calculateRent(3);
    }
}























