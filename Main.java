import java.util.ArrayList;
import java.util.Scanner;

abstract class Account {
    private int accountNumber;
    private String customerName;
    private double balance;

    public Account(int accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public void display() {
        System.out.println("----------------------------");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + customerName);
        System.out.println("Balance    : " + balance);
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Amount Deposited Successfully");
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Display All Accounts");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    accounts.add(new SavingsAccount(accNo, name, bal));

                    System.out.println("Account Created Successfully");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int dAcc = sc.nextInt();

                    for (Account a : accounts) {
                        if (a.getAccountNumber() == dAcc) {
                            System.out.print("Enter Deposit Amount: ");
                            double amt = sc.nextDouble();
                            a.deposit(amt);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int wAcc = sc.nextInt();

                    for (Account a : accounts) {
                        if (a.getAccountNumber() == wAcc) {
                            System.out.print("Enter Withdraw Amount: ");
                            double amt = sc.nextDouble();
                            a.withdraw(amt);
                        }
                    }
                    break;

                case 4:
                    for (Account a : accounts) {
                        a.display();
                    }
                    break;

                case 5:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}