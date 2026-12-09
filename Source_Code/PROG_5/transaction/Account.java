package transaction;

public class Account {
    private int accountNumber;
    private double balance;
    private double totalDeposit = 0;
    private double totalWithdraw = 0;

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            totalDeposit = totalDeposit + amount;
            System.out.println("Deposited Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance. Cannot withdraw Rs. "
                    + amount);
        } else if (amount <= 0) {
            System.out.println("Invalid withdraw amount");
        } else {
            balance = balance - amount;
            totalWithdraw = totalWithdraw + amount;
            System.out.println("Withdrawn Rs. " + amount);
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getTotalDeposit() {
        return totalDeposit;
    }

    public double getTotalWithdraw() {
        return totalWithdraw;
    }
}
