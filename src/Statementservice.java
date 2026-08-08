import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Statementservice {

    // Accounts sorted by Account ID
    private TreeMap<Integer, Account> accountsById = new TreeMap<>();

    // Accounts sorted by Balance
    private TreeMap<Double, Account> accountsByBalance =
            new TreeMap<>();

    // Transactions sorted by Date and Time
    private TreeMap<LocalDateTime, Transaction> transactions =
            new TreeMap<>();

    public void addAccount(Account account) {

        accountsById.put(account.getId(), account);

        accountsByBalance.put(
                account.getBalance(),
                account
        );
    }

    public void addTransaction(Transaction transaction) {

        transactions.put(
                transaction.getDateTime(),
                transaction
        );
    }

    // Display accounts sorted by ID
    public void displayAccountsById() {

        System.out.println("\n===== Accounts Sorted By ID =====");

        accountsById.forEach((id, account) ->
                System.out.println(
                        "ID : " + id +
                        " | Name : " + account.getCustomerName() +
                        " | Balance : " + account.getBalance()
                )
        );
    }

    // Display accounts sorted by Balance
    public void displayAccountsByBalance() {

        System.out.println("\n===== Accounts Sorted By Balance =====");

        accountsByBalance.forEach((balance, account) ->
                System.out.println(
                        "ID : " + account.getId() +
                        " | Name : " + account.getCustomerName() +
                        " | Balance : " + balance
                )
        );
    }

    // Find first account ID greater than or equal to given ID
    public void findCeilingAccount(int id) {

        Integer result = accountsById.ceilingKey(id);

        if (result != null) {
            System.out.println(
                    "Ceiling Account ID : " + result
            );
        } else {
            System.out.println("No Account Found");
        }
    }

    // Find last account ID less than or equal to given ID
    public void findFloorAccount(int id) {

        Integer result = accountsById.floorKey(id);

        if (result != null) {
            System.out.println(
                    "Floor Account ID : " + result
            );
        } else {
            System.out.println("No Account Found");
        }
    }

    // Display transactions between two dates
    public void displayTransactionsBetween(
            LocalDateTime start,
            LocalDateTime end) {

        System.out.println("\n===== Transaction Statement =====");

        NavigableMap<LocalDateTime, Transaction> statement =
                transactions.subMap(start, true, end, false);

        if (statement.isEmpty()) {
            System.out.println("No Transactions Found");
            return;
        }

        statement.forEach((dateTime, transaction) ->
                System.out.println(transaction)
        );
    }
}
