class Vehicle {
    String vehicleNumber;
    String brand;
    int rentPerDay;

    Vehicle(String vehicleNumber, String brand, int rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    int calculateRent(int days) {
        return rentPerDay * days;
    }

    void display() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
    }
}

// Car class
class Car extends Vehicle {

    Car(String vehicleNumber, String brand, int rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    int calculateRent(int days) {
        return rentPerDay * days + 500; // simple extra charge
    }
}

// Bike class
class Bike extends Vehicle {

    Bike(String vehicleNumber, String brand, int rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    int calculateRent(int days) {
        return rentPerDay * days - 100; // simple discount
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Car car = new Car("CG10A1234", "Honda", 1000);
        Bike bike = new Bike("CG10B5678", "Yamaha", 400);

        int days = 3;

        System.out.println("Car Details:");
        car.display();
        System.out.println("Car Rent: " + car.calculateRent(days));

        System.out.println("\nBike Details:");
        bike.display();
        System.out.println("Bike Rent: " + bike.calculateRent(days));
    }
}