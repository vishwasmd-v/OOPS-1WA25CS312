import transaction.*;
import reports.*;

public class Main {
    public static void main(String[] args) {
        Account acc = new Account(1001, 5000);

        acc.deposit(2000);
        acc.withdraw(1500);
        acc.withdraw(10000);   // more than balance

        Report r = new Report();
        r.generateReport(acc);
    }
}
