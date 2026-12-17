
class Employee {

    // Instance variables
    int employeeId;
    String name;
    double salary;

    // Static variables
    static int nextId = 1001;
    static int totalEmployees = 0;

    // Constructor
    Employee(String name, double salary) {

        this.employeeId = nextId++;

        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    // Display employee details
    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: Rs." + salary);

        System.out.println("-------------------------");
    }

    // Static method to display total employees
    static void displayTotalEmployees() {

        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating five employee objects
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Kumar", 35000);
        Employee e4 = new Employee("Ravi", 40000);
        Employee e5 = new Employee("Priya", 45000);

        // Display employee details
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        // Display total employee count
        Employee.displayTotalEmployees();
    }
}