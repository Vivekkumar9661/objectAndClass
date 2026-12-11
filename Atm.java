
import java.util.Scanner;

class ATM {

    // Instance Variables (Encapsulation)
    private String accountHolder;
    private String accountNumber;
    private int pin;
    private double balance;
    private boolean isVerified = false;

    // Parameterized Constructor
    ATM(String accountHolder, String accountNumber,
            int pin, double balance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // PIN Verification
    void verifyPin(Scanner sc) {

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter Your ATM PIN : ");
            int enteredPin = sc.nextInt();

            if (enteredPin == pin) {
                isVerified = true;
                System.out.println("PIN Verified Successfully!");
                break;
            } else {
                System.out.println("Incorrect PIN!");
                System.out.println("Remaining Attempts : " + (3 - i));
            }
        }

        if (isVerified) {
            showMenu(sc);
        } else {
            System.out.println("ATM Access Blocked!");
        }
    }

    // Check Balance
    void checkBalance() {

        System.out.println("Available Balance : Rs. " + balance);
    }

    // Deposit Money
    void depositMoney(double amount) {

        if (amount > 0 && Double.isFinite(amount)) {

            balance = balance + amount;

            System.out.println("Money Deposited Successfully!");
            System.out.println("Updated Balance : Rs. " + balance);

        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    // Withdraw Money
    void withdrawMoney(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid Withdrawal Amount!");

        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");

        } else if (amount > 20000) {
            System.out.println("Maximum Withdrawal Limit is Rs. 20000");

        } else if (amount % 100 != 0) {
            System.out.println("Enter Amount in Multiples of 100");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance : Rs. " + balance);
        }
    }

    // Display Account Details
    void displayDetails() {

        System.out.println("\n======= ACCOUNT DETAILS =======");

        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Available Balance : Rs. " + balance);

        System.out.println("===============================");
    }

    // ATM Menu
    void showMenu(Scanner sc) {

        int choice;

        do {

            System.out.println("\n========== ATM MENU ==========");

            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1 ->
                    checkBalance();

                case 2 -> {
                    System.out.print("Enter Deposit Amount : ");
                    double amount = sc.nextDouble();

                    depositMoney(amount);
                }

                case 3 -> {
                    System.out.print("Enter Withdrawal Amount : ");
                    double amount = sc.nextDouble();

                    withdrawMoney(amount);
                }

                case 4 ->
                    displayDetails();

                case 5 -> {
                    isVerified = false;
                    System.out.println("Thank You for Using Our ATM!");
                }

                default ->
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // Main Method
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("======= CREATE BANK ACCOUNT =======");

            System.out.print("Enter Account Holder Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Account Number : ");
            String accountNumber = sc.nextLine();

            System.out.print("Create ATM PIN : ");
            int pin = sc.nextInt();

            System.out.print("Enter Initial Balance : ");
            double balance = sc.nextDouble();

            // Validate PIN and Balance
            if (pin < 1000 || pin > 9999) {

                System.out.println("PIN Must Contain 4 Digits!");

            } else if (balance < 0 || !Double.isFinite(balance)) {

                System.out.println("Invalid Initial Balance!");

            } else {

                // Object Creation
                ATM a1 = new ATM(name, accountNumber, pin, balance);

                System.out.println("\n======= WELCOME TO ATM =======");

                a1.verifyPin(sc);
            }
        }
    }
}
