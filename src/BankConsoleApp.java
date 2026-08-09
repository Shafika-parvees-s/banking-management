import java.util.Scanner;
import java.time.LocalDateTime;

public class BankConsoleApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Transfer Money");
            System.out.println("5.Check Balance");
            System.out.println("6.Close Account");
            System.out.println("7.Transaction History");
            System.out.println("8.Display Accounts By ID");
            System.out.println("9.Display Accounts By Balance");
            System.out.println("10.Find Ceiling Account");
            System.out.println("11.Find Floor Account");
            System.out.println("12.Transaction Statement");
            System.out.println("13.Exit");
            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Account ID : ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter Balance : ");
                        double balance = sc.nextDouble();

                        bank.createAccount(id, name, balance);

                        break;

                    case 2:

                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();

                        System.out.print("Enter Amount : ");
                        double amount = sc.nextDouble();

                        bank.deposit(id, amount);

                        break;

                    case 3:

                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();

                        System.out.print("Enter Amount : ");
                        amount = sc.nextDouble();

                        bank.withdraw(id, amount);

                        break;
                    case 4:
                        System.out.print("Enter Sender Account ID : ");
                        int fromId = sc.nextInt();
                        System.out.print("Enter Receiver Account ID : ");
                        int toId = sc.nextInt();
                        System.out.print("Enter Transfer Amount : ");
                        double transferAmount = sc.nextDouble();
                        bank.transfer(fromId, toId, transferAmount);
                        break;
                    case 5:
                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();
                        bank.checkBalance(id);
                        break;
                    case 6:
                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();
                        bank.closeAccount(id);
                        break;
                    case 7:
                        bank.showTransactions();
                        break;
                    case 8:
                        bank.displayAccountsById();
                        break;
                    case 9:
                        bank.displayAccountsByBalance();
                        break;
                    case 10:
                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();
                        bank.findCeilingAccount(id);
                        break;
                    case 11:
                        System.out.print("Enter Account ID : ");
                        id = sc.nextInt();
                        bank.findFloorAccount(id);
                        break;
                    case 12:
                        sc.nextLine();
                        System.out.print("Enter Start Date (yyyy-MM-dd) : ");
                        String startDate = sc.nextLine();
                        System.out.print("Enter End Date (yyyy-MM-dd) : ");
                        String endDate = sc.nextLine();
                        java.time.LocalDateTime start =java.time.LocalDate.parse(startDate).atStartOfDay();
                        java.time.LocalDateTime end =java.time.LocalDate.parse(endDate).plusDays(1).atStartOfDay();
                        bank.showStatement(start, end);
                        break;
                    case 13:
                        System.out.println("Thank You");
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println(e.getMessage());
            }
        } while (choice != 13);
        sc.close();
    }
}