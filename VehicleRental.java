
class Vehicle {
    String regNo;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle Default Constructor");
        regNo = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    // Parameterized constructor
    Vehicle(String regNo, String brand, double rent) {
        System.out.println("Vehicle Parameterized Constructor");
        this.regNo = regNo;
        this.brand = brand;
        rentPerDay = rent;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        regNo = v.regNo;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car Default Constructor");
        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    Car(String reg, String brand, double rent,
        int seats, boolean ac) {

        super(reg, brand, rent);
        System.out.println("Car Parameterized Constructor");

        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");

        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void display() {
        super.display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("Full Details:");
        Car c1 = new Car("TN01AB1234", "Honda",
                         1000, 5, true);
        c1.display();

        System.out.println("\nPlaceholder:");
        Car c2 = new Car();
        c2.display();

        System.out.println("\nCopy Vehicle:");
        Car c3 = new Car(c1);
        c3.display();

        System.out.println("\nTotal Rent:");
        System.out.println("Rent: " + c1.calculateRent(3));
    }
}

