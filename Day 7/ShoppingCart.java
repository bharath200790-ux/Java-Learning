
class ShoppingCart {

    // Instance variables
    String customerName;
    int cartProducts = 0;

    // Static variable
    static int totalProducts = 0;

    // Constructor
    ShoppingCart(String customerName) {

        this.customerName = customerName;
    }

    // Instance method to add products
    void addProduct(int quantity) {

        cartProducts += quantity;

        totalProducts += quantity;

        System.out.println(quantity + " products added to "
                           + customerName + "'s cart.");
    }

    // Instance method to display individual cart
    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);

        System.out.println("-------------------------");
    }

    // Static method to display overall product count
    static void displayTotalProducts() {

        System.out.println("Total Products Across All Carts: "
                           + totalProducts);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating customer objects
        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Bala");
        ShoppingCart c3 = new ShoppingCart("Kumar");

        // Adding products to individual carts
        c1.addProduct(3);
        c2.addProduct(2);
        c3.addProduct(4);

        // Display individual cart details
        System.out.println("\nIndividual Cart Details");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        // Display overall product count
        System.out.println("Overall Shopping Cart Summary");

        ShoppingCart.displayTotalProducts();
    }
}
