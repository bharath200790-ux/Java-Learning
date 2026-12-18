
class Product {

    // Instance variables
    int productId;
    String productName;
    double price;

    // Static variable
    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax Percentage: " + taxPercentage + "%");
        System.out.println("-----------------------------------");
    }

    // Constructor
    Product(int productId, String productName, double price) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Static method to update tax
    static void updateTax(double newTax) {

        taxPercentage = newTax;

        System.out.println("\nTax Percentage Updated to: "
                + taxPercentage + "%");
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {

        double taxAmount = price * taxPercentage / 100;

        return price + taxAmount;
    }

    // Instance method to display product details
    void displayDetails() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs." + price);

        System.out.println("Final Price: Rs."
                + calculateFinalPrice(price));

        System.out.println("----------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating product objects
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphone", 2000);

        // Display prices before tax revision
        System.out.println("\n--- Before Tax Revision ---");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Update tax percentage
        Product.updateTax(12.0);

        // Display prices after tax revision
        System.out.println("\n--- After Tax Revision ---");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Calculate price without creating a Product object
        double result = Product.calculateFinalPrice(10000);

        System.out.println("Final price for Rs.10000: Rs." + result);
    }
}
