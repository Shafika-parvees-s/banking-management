import java.time.LocalDateTime;

public class Transaction {

    private String type;
    private int accountNumber;
    private double amount;
    private LocalDateTime dateTime;

    public Transaction(String type, int accountNumber, double amount) {
        this.type = type;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        return "Transaction Type : " + type +
               "\nAccount Number  : " + accountNumber +
               "\nAmount          : " + amount +
               "\nDate & Time     : " + dateTime +
               "\n-------------------------------";
    }
}