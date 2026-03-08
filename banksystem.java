import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class banksystem {

    public static class BankAccount {
        int accountNumber;
        double currentBalance;
        static int totalAccounts = 0;
        static double totalBankBalance = 0;

        public BankAccount(int accountNumber, double initialBalance) {
            this.accountNumber = accountNumber;
            this.currentBalance = initialBalance;


            totalAccounts++;
            totalBankBalance += initialBalance;
        }

        public static void showSummary() {
            System.out.println("Number of accounts in branch: " + totalAccounts);
            System.out.println("Total balance across all accounts: " + totalBankBalance);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<BankAccount> branchAccounts = new ArrayList<>();

        System.out.println("Enter the number of accounts to create:");
        int numberOfAccounts = scanner.nextInt();

        for (int i = 0; i < numberOfAccounts; i++) {
            System.out.println("Enter account number for account " + (i + 1) + ":");
            int accId = scanner.nextInt();

            System.out.println("Enter initial deposit for this account:");
            double initialDeposit = scanner.nextDouble();

            branchAccounts.add(new BankAccount(accId, initialDeposit));
        }

        BankAccount.showSummary();
    }
}
