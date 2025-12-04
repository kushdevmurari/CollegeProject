import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class BankManagementSystem {

    static final class BankAccount {
        String name;
        int pin;
        long accountNumber;
        double balance;
        ArrayList<String> transactions = new ArrayList<>();

        static long accCounter = 10000000;

        BankAccount(String name, int pin) {
            this.name = name;
            this.pin = pin;
            this.balance = 0;
            this.accountNumber = accCounter++;
            saveTransaction("Account Created");
        }

        void checkBalance() {
            System.out.println("Current Balance: ₹" + balance);
        }

        void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid amount!");
                return;
            }
            balance += amount;
            saveTransaction("Deposited ₹" + amount);
            System.out.println("Amount Deposited Successfully!");
        }

        void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid amount!");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient Balance!");
                return;
            }
            balance -= amount;
            saveTransaction("Withdrawn ₹" + amount);
            System.out.println("Withdrawal Successful!");
        }

        void transfer(BankAccount receiver, double amount) {
            if (amount <= 0) {
                System.out.println("Invalid amount!");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient Balance!");
                return;
            }

            balance -= amount;
            receiver.balance += amount;

            saveTransaction("Transferred ₹" + amount + " to Acc " + receiver.accountNumber);
            receiver.saveTransaction("Received ₹" + amount + " from Acc " + this.accountNumber);

            System.out.println("Transfer Successful!");
        }

        void miniStatement() {
            System.out.println("\n====== MINI STATEMENT ======");
            for (String t : transactions) {
                System.out.println(t);
            }
        }

        void saveTransaction(String text) {
            String time = LocalDateTime.now().toString().replace("T", "  ");
            transactions.add(time + " - " + text);
        }
    }

    static Scanner sc = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("====== BANK MANAGEMENT SYSTEM ======");

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Thank you for using our bank!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter Your Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Set 4-digit PIN: ");
        int pin = sc.nextInt();

        BankAccount acc = new BankAccount(name, pin);
        accounts.add(acc);

        System.out.println("\nAccount Created Successfully!");
        System.out.println("Your Account Number: " + acc.accountNumber);
    }

    static void login() {
        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        BankAccount user = null;
        for (BankAccount a : accounts) {
            if (a.accountNumber == accNo) {
                user = a;
                break;
            }
        }

        if (user == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (user.pin != pin) {
            System.out.println("Incorrect PIN!");
            return;
        }

        System.out.println("\nLogin Successful! Welcome " + user.name);
        dashboard(user);
    }

    static void dashboard(BankAccount user) {
        while (true) {
            System.out.println("\n====== MENU ======");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Money");
            System.out.println("5. Mini Statement");
            System.out.println("6. Logout");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> user.checkBalance();
                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double amt = sc.nextDouble();
                    user.deposit(amt);
                }
                case 3 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double amt = sc.nextDouble();
                    user.withdraw(amt);
                }
                case 4 -> transferMoney(user);
                case 5 -> user.miniStatement();
                case 6 -> {
                    System.out.println("Logged out successfully.");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    
    static void transferMoney(BankAccount sender) {
        System.out.print("Enter Receiver Account Number: ");
        long accNo = sc.nextLong();

        BankAccount receiver = null;
        for (BankAccount a : accounts) {
            if (a.accountNumber == accNo) {
                receiver = a;
                break;
            }
        }

        if (receiver == null) {
            System.out.println("Receiver not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amt = sc.nextDouble();

        sender.transfer(receiver, amt);
    }
}
