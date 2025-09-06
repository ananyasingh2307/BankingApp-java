import java.util.Scanner;

class Account {
    int accountNumber;
    String name;
    double balance;
    String email;
    String phone;

    Account(int accountNumber, String name, double balance, String email, String phone) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.email = email;
        this.phone = phone;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. New Balance: " + balance);
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    void updateContact(String email, String phone) {
        this.email = email;
        this.phone = phone;
        System.out.println("Contact updated successfully.");
    }
}

public class BankingApp {
    static Account[] accounts = new Account[100];
    static int count = 0;
    static int nextAccNo = 1001;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Update Contact");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> viewAccount();
                case 5 -> updateContact();
                case 6 -> { System.out.println("Thank you!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        accounts[count] = new Account(nextAccNo, name, bal, email, phone);
        System.out.println("Account created with Number: " + nextAccNo);
        count++;
        nextAccNo++;
    }

    static Account findAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accountNumber == accNo) return accounts[i];
        }
        return null;
    }

    static void depositMoney() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        Account acc = findAccount(accNo);
        if (acc != null) acc.deposit(amt);
        else System.out.println("Account not found.");
    }

    static void withdrawMoney() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        Account acc = findAccount(accNo);
        if (acc != null) acc.withdraw(amt);
        else System.out.println("Account not found.");
    }

    static void viewAccount() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        Account acc = findAccount(accNo);
        if (acc != null) acc.displayDetails();
        else System.out.println("Account not found.");
    }

    static void updateContact() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter new email: ");
            String email = sc.nextLine();
            System.out.print("Enter new phone: ");
            String phone = sc.nextLine();
            acc.updateContact(email, phone);
        } else {
            System.out.println("Account not found.");
        }
    }
}