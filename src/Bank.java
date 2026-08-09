import java.util.HashMap;
import java.util.ArrayList;
public class Bank {
    HashMap<Integer, Account> accounts = new HashMap<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private Statementservice Statementservice = new Statementservice();
    public void createAccount(int id, String name, double balance) {
        Account account = new Account(id, name, balance);
        accounts.put(id, account);
        Statementservice.addAccount(account);
        System.out.println("Account Created Successfully");
    }
        public void deposit(int id, double amount)
        throws AccountNotFoundException {
            if (!accounts.containsKey(id))
                throw new AccountNotFoundException("Account Not Found");
            Account a = accounts.get(id);
            a.setBalance(a.getBalance() + amount);
            Transaction transaction =new Transaction("Deposit", id, amount);
            transactions.add(transaction);
            Statementservice.addTransaction(transaction);
            System.out.println("Amount Deposited");
}
    public void withdraw(int id, double amount)
        throws AccountNotFoundException, InsufficientFundsException {
    if (!accounts.containsKey(id))
        throw new AccountNotFoundException("Account Not Found");
    Account a = accounts.get(id);
    if (amount > a.getBalance())
        throw new InsufficientFundsException("Insufficient Balance");
    a.setBalance(a.getBalance() - amount);
    Transaction transaction =
            new Transaction("Withdraw", id, amount);
    transactions.add(transaction);
    Statementservice.addTransaction(transaction);
    System.out.println("Amount Withdrawn");
}
public void transfer(int fromId, int toId, double amount)
        throws AccountNotFoundException, InsufficientFundsException {

    if (!accounts.containsKey(fromId))
        throw new AccountNotFoundException("Sender Account Not Found");

    if (!accounts.containsKey(toId))
        throw new AccountNotFoundException("Receiver Account Not Found");

    if (fromId == toId) {
        System.out.println("Cannot Transfer To Same Account");
        return;
    }

    if (amount <= 0) {
        System.out.println("Transfer Amount Must Be Greater Than Zero");
        return;
    }

    Account sender = accounts.get(fromId);
    Account receiver = accounts.get(toId);
    if (amount > sender.getBalance())
        throw new InsufficientFundsException("Insufficient Balance");
    sender.setBalance(sender.getBalance() - amount);
    receiver.setBalance(receiver.getBalance() + amount);
    Transaction sentTransaction =
            new Transaction("Transfer Sent", fromId, amount);
    Transaction receivedTransaction =
            new Transaction("Transfer Received", toId, amount);
    transactions.add(sentTransaction);
    transactions.add(receivedTransaction);
    Statementservice.addTransaction(sentTransaction);
    Statementservice.addTransaction(receivedTransaction);
    System.out.println("Money Transferred Successfully");
}
    public void checkBalance(int id)
            throws AccountNotFoundException {

        if (!accounts.containsKey(id))
            throw new AccountNotFoundException("Account Not Found");

        System.out.println("Balance : " + accounts.get(id).getBalance());
    }

    public void closeAccount(int id)
            throws AccountNotFoundException {

        if (!accounts.containsKey(id))
            throw new AccountNotFoundException("Account Not Found");

        accounts.remove(id);

        System.out.println("Account Closed");
    }
    public void showTransactions() {

    if (transactions.isEmpty()) {
        System.out.println("No Transactions Found");
        return;
    }

    for (Transaction t : transactions) {
        System.out.println(t);
    }
}
public void displayAccountsById() {
    Statementservice.displayAccountsById();
}

public void displayAccountsByBalance() {
    Statementservice.displayAccountsByBalance();
}

public void findCeilingAccount(int id) {
    Statementservice.findCeilingAccount(id);
}

public void findFloorAccount(int id) {
    Statementservice.findFloorAccount(id);
}
public void showStatement(
        java.time.LocalDateTime start,
        java.time.LocalDateTime end) {

    Statementservice.displayTransactionsBetween(start, end);
}
}