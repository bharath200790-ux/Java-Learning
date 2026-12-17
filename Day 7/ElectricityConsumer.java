
class ElectricityConsumer {

    // Instance variables
    int consumerNumber;
    double unitsConsumed;

    // Static variable
    static double pricePerUnit = 5.50;

    // Constructor
    ElectricityConsumer(int consumerNumber, double unitsConsumed) {

        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    // Static method to update electricity rate
    static void updateRate(double newRate) {

        pricePerUnit = newRate;
    }

    // Static method to calculate bill
    static double calculateBill(double units) {

        return units * pricePerUnit;
    }

    // Instance method to display consumer details
    void displayDetails() {

        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs." + pricePerUnit);

        System.out.println("Bill Amount: Rs."
                           + calculateBill(unitsConsumed));

        System.out.println("-------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating three consumer objects
        ElectricityConsumer c1 =
                new ElectricityConsumer(101, 100);

        ElectricityConsumer c2 =
                new ElectricityConsumer(102, 200);

        ElectricityConsumer c3 =
                new ElectricityConsumer(103, 300);

        // Display bills before rate change
        System.out.println("INITIAL ELECTRICITY RATE: Rs.5.50");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        // Calculate bill without consumer object
        System.out.println("Bill for 150 units: Rs."
                + ElectricityConsumer.calculateBill(150));

        // Update electricity rate
        ElectricityConsumer.updateRate(7.00);

        // Display bills after rate change
        System.out.println("\nUPDATED ELECTRICITY RATE: Rs.7.00");

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();

        // Calculate bill using updated rate
        System.out.println("Bill for 150 units: Rs."
                + ElectricityConsumer.calculateBill(150));
    }
}
