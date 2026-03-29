import java.util.Scanner;

// 1. CUSTOM EXCEPTION: Demonstrates you know how to handle specific errors gracefully.
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// 2. ENCAPSULATION: The balance is strictly protected.
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    // Controlled modification of the private balance
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Success: Deposited ₹" + amount + ". New Balance: ₹" + balance);
        } else {
            System.out.println("Error: Deposit amount must be greater than zero.");
        }
    }

    // The method throws our custom exception if rules are violated
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Transaction Failed: You only have ₹" + balance + " in your account.");
        } else if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
        } else {
            balance -= amount;
            System.out.println("Success: Withdrawn ₹" + amount + ". Remaining Balance: ₹" + balance);
        }
    }
}

// 3. MAIN INTERFACE
public class BankingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Create a dummy account to test with
        BankAccount myAccount = new BankAccount("TCS-90210", "Pritam", 5000.00);
        boolean running = true;

        System.out.println("Welcome to the Core Banking System");
        System.out.println("Account Holder: " + myAccount.getAccountHolder());

        while (running) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + myAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmt = scanner.nextDouble();
                    myAccount.deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmt = scanner.nextDouble();
                    // EXCEPTION HANDLING: Try-Catch block to catch our custom error
                    try {
                        myAccount.withdraw(withdrawAmt);
                    } catch (InsufficientFundsException e) {
                        System.out.println(e.getMessage()); // Prints our custom error string
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}