import java.util.Scanner;

// Base Class
abstract class Account {
    private String accountHolderName;
    private int accountNumber;
    protected double balance;

    public Account(String name, int number, double initialDeposit) {
        this.accountHolderName = name;
        this.accountNumber = number;
        this.balance = initialDeposit;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public void displayAccountInfo() {
        System.out.println("Name: " + accountHolderName);
        System.out.println("Account #: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
}

// Derived Class (Inheritance + Polymorphism)
class SavingsAccount extends Account {
    private final double withdrawalLimit = 1000;

    public SavingsAccount(String name, int number, double initialDeposit) {
        super(name, number, initialDeposit);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else if (amount > withdrawalLimit) {
            System.out.println("Withdrawal exceeds limit of $" + withdrawalLimit);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        }
    }
}

// Main App (Abstraction of logic)
public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        int accNum = sc.nextInt();

        System.out.print("Enter initial deposit: ");
        double deposit = sc.nextDouble();

        SavingsAccount account = new SavingsAccount(name, accNum, deposit);

        int choice;
        do {
            System.out.println("\n----- Banking Menu -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Show Account Info");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Amount to withdraw: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    System.out.println("Current Balance: $" + account.getBalance());
                    break;
                case 4:
                    account.displayAccountInfo();
                    break;
                case 5:
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 5);

        sc.close();
    }
}
