import java.util.Scanner;
abstract class AbstractBankList {
    public abstract void addAccount(String name, int accNumber, double balance);
    public abstract void showAccounts();
}
class AccountNode {
    String customerName;
    int accountNumber;
    double balance;
    AccountNode next;
    AccountNode prev;

    public AccountNode(String name, int accNumber, double balance) {
        this.customerName = name;
        this.accountNumber = accNumber;
        this.balance = balance;
        this.next = null;
        this.prev = null;
    }
}

class BankAccountList extends AbstractBankList {
    private AccountNode head;

    @Override
    public void addAccount(String name, int accNumber, double balance) {
        AccountNode newAccount = new AccountNode(name, accNumber, balance);
        if (head == null) {
            head = newAccount;
        } else {
            AccountNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newAccount;
            newAccount.prev = temp;
        }
        System.out.println("Account added for " + name);
    }

    @Override
    public void showAccounts() {
        if (head == null) {
            System.out.println("No accounts to show.");
            return;
        }
        AccountNode temp = head;
        System.out.println("=== Bank Accounts ===");
        while (temp != null) {
            System.out.println("Account No: " + temp.accountNumber +
                               ", Customer: " + temp.customerName +
                               ", Balance: ₹" + temp.balance);
            temp = temp.next;
        }
        System.out.println("====================");
    }

    public void deposit(int accNumber, double amount) {
        AccountNode temp = head;
        while (temp != null) {
            if (temp.accountNumber == accNumber) {
                temp.balance += amount;
                System.out.println("₹" + amount + " deposited to account " + accNumber);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Account not found.");
    }

    public void withdraw(int accNumber, double amount) {
        AccountNode temp = head;
        while (temp != null) {
            if (temp.accountNumber == accNumber) {
                if (temp.balance >= amount) {
                    temp.balance -= amount;
                    System.out.println("₹" + amount + " withdrawn from account " + accNumber);
                } else {
                    System.out.println("Insufficient balance.");
                }
                return;
            }
            temp = temp.next;
        }
        System.out.println("Account not found.");
    }
}

// Main class
public class SimpleBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccountList bank = new BankAccountList();
        int choice;

        do {
            System.out.println("\n==== Banking Menu ====");
            System.out.println("1. Add Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Account Number: ");
                    int accNum = sc.nextInt();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();
                    bank.addAccount(name, accNum, bal);
                    break;

                case 2:
                    bank.showAccounts();
                    break;

                case 3:
                    System.out.print("Account Number to deposit: ");
                    int depAcc = sc.nextInt();
                    System.out.print("Amount to deposit: ");
                    double depAmt = sc.nextDouble();
                    bank.deposit(depAcc, depAmt);
                    break;

                case 4:
                    System.out.print("Account Number to withdraw: ");
                    int withAcc = sc.nextInt();
                    System.out.print("Amount to withdraw: ");
                    double withAmt = sc.nextDouble();
                    bank.withdraw(withAcc, withAmt);
                    break;

                case 5:
                    System.out.println("Exiting Banking System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
