class Vehicle {
    String vehicleNumber;
    String brand;
    double rentPerDay;

    Vehicle(String vehicleNumber, String brand, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
    }

    double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Car extends Vehicle {

    Car(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    double calculateRent(int days) {
        return (rentPerDay + 200) * days;
    }
}

class Bike extends Vehicle {

    Bike(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }

    @Override
    double calculateRent(int days) {
        return (rentPerDay + 50) * days;
    }
}

public class VehicleRentalManagementSystem {
    public static void main(String[] args) {

        Vehicle v1 = new Car("CG07C1234", "Hyundai", 800);
        Vehicle v2 = new Bike("CG07B5678", "Honda", 250);

        int days = 3;

        System.out.println("----- Car Details -----");
        v1.displayDetails();
        System.out.println("Rent for " + days + " days: ₹" + v1.calculateRent(days));

        System.out.println();

        System.out.println("----- Bike Details -----");
        v2.displayDetails();
        System.out.println("Rent for " + days + " days: ₹" + v2.calculateRent(days));
    }
}n("Bike Rent: " + bike.calculateRent(days));
    }
}
