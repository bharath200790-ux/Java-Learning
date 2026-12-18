
class User {

    // Instance variables
    String username;
    String password;
    int loginAttempts = 0;
    boolean isLocked = false;

    // Static variable - common security policy
    static final int MAX_ATTEMPTS = 3;

    // Static block
    static {
        System.out.println("Login Security System Initialized!");
        System.out.println("Maximum Login Attempts: " + MAX_ATTEMPTS);
        System.out.println("----------------------------------");
    }

    // Constructor
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Static method to check login eligibility
    static boolean isEligible(User user) {
        return !user.isLocked &&
               user.loginAttempts < MAX_ATTEMPTS;
    }

    // Login method
    void login(String enteredPassword) {

        // Check whether user can attempt login
        if (!isEligible(this)) {
            System.out.println(username + ": Account is locked!");
            return;
        }

        // Verify password
        if (password.equals(enteredPassword)) {
            System.out.println(username + ": Login successful!");
        } else {
            loginAttempts++;

            System.out.println(username + ": Incorrect password!");
            System.out.println("Attempts: " + loginAttempts);

            // Lock account after reaching limit
            if (loginAttempts == MAX_ATTEMPTS) {
                isLocked = true;
                System.out.println(username + ": Account locked!");
            }
        }
    }

    // Display user status
    void displayStatus() {
        System.out.println("Username: " + username);
        System.out.println("Login Attempts: " + loginAttempts);
        System.out.println("Account Locked: " + isLocked);
        System.out.println("----------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating three users
        User u1 = new User("Arun", "arun123");
        User u2 = new User("Bala", "bala123");
        User u3 = new User("Kumar", "kumar123");

        // User 1 - Successful login
        System.out.println("\n--- Arun Login ---");
        u1.login("arun123");

        // User 2 - Incorrect password, then success
        System.out.println("\n--- Bala Login ---");
        u2.login("wrong123");
        u2.login("bala123");

        // User 3 - Three incorrect attempts
        System.out.println("\n--- Kumar Login ---");
        u3.login("wrong1");
        u3.login("wrong2");
        u3.login("wrong3");

        // Trying again after account lock
        u3.login("kumar123");

        // Display all user statuses
        System.out.println("\n--- Final User Status ---");
        u1.displayStatus();
        u2.displayStatus();
        u3.displayStatus();

        // Check eligibility using static method
        System.out.println("Arun Eligible: " + User.isEligible(u1));
        System.out.println("Bala Eligible: " + User.isEligible(u2));
        System.out.println("Kumar Eligible: " + User.isEligible(u3));
    }
}
