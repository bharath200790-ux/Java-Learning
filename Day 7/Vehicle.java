
class Vehicle {

    // Instance variables
    String registrationNumber;
    String vehicleType;

    // Static variable
    static int totalVehicles = 0;

    // Constructor
    Vehicle(String registrationNumber, String vehicleType) {

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        // Increment vehicle count
        totalVehicles++;
    }

    // Static method to compare categories
    static boolean compareCategory(Vehicle v1, Vehicle v2) {

        return v1.vehicleType.equals(v2.vehicleType);
    }

    // Display vehicle details
    void displayDetails() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("-------------------------");
    }

    // Static method to display total vehicles
    static void displayTotalVehicles() {

        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating vehicle objects
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");

        // Display vehicle details
        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();

        // Display total vehicle count
        Vehicle.displayTotalVehicles();

        // Compare vehicle categories
        System.out.println("V1 and V2 Same Category: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("V1 and V3 Same Category: "
                + Vehicle.compareCategory(v1, v3));
    }
}
