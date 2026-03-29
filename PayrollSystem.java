import java.util.ArrayList;
import java.util.List;

// 1. ABSTRACTION: An abstract class acts as a master template. You cannot create a generic "Employee".
abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    // ABSTRACT METHOD: Every child class MUST provide its own formula for this.
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Salary: ₹" + calculateSalary();
    }
}

// 2. INHERITANCE (Child 1): Full-time employees get a fixed monthly salary.
class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id); // Passes name and id up to the parent class
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

// 3. INHERITANCE (Child 2): Contract employees get paid by the hour.
class ContractEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public ContractEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

// 4. MAIN INTERFACE
public class PayrollSystem {
    public static void main(String[] args) {
        // Using an ArrayList to hold any object that is an "Employee"
        List<Employee> employeeDatabase = new ArrayList<>();

        // Adding different types of employees to the same list
        employeeDatabase.add(new FullTimeEmployee("Alice (Manager)", 101, 85000.0));
        employeeDatabase.add(new ContractEmployee("Bob (Freelancer)", 102, 120, 500.0)); // 120 hours @ 500/hr
        
        System.out.println("--- Corporate Payroll Report ---");

        // 5. POLYMORPHISM IN ACTION: 
        // We call the exact same method (.calculateSalary()) on every person in the list.
        // Java is smart enough to know WHICH formula to use based on the employee type.
        for (Employee emp : employeeDatabase) {
            System.out.println(emp.toString());
        }
    }
}