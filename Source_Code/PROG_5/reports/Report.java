package reports;

import transaction.Account;

public class Report {
    public void generateReport(Account acc) {
        System.out.println("\n----- Transaction Report -----");
        System.out.println("Account Number  : " + acc.getAccountNumber());
        System.out.println("Total Deposited : Rs. " + acc.getTotalDeposit());
        System.out.println("Total Withdrawn : Rs. " + acc.getTotalWithdraw());
        System.out.println("Current Balance : Rs. " + acc.getBalance());
        System.out.println("------------------------------");
    }
}
