// Create a class BankAccount with three instance variables:
// - String accountHolder
// - int accountNumber
// - double balance
// Requirements
// 1. Create a parameterized constructor to initialize all three variables using the this keyword.
// 2. Create a deposit(double amount) method to add money to the balance.
// 3. Create a withdraw(double amount) method to withdraw money.
// If the withdrawal amount is greater than the balance, print "Insufficient Balance".
// 4. Create a display() method to print account details.
// 5. Create two objects with different account details.

class BankAccount{
    String accountHolder;
    int accountNumber;
    double balance;

    BankAccount(String accountHolder, int accountNumber,double balance ){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

       
    }
     void deposite(double amount){
        balance = balance + amount;
        System.out.println("addMony :- "+balance);
     }
     void withdraw(double amount){
         if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else{
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        }
     }

     public static void main(String[] args){
        BankAccount b1 = new BankAccount("Ram",40987340, 890000.0);
        BankAccount b2 = new BankAccount("Ramesh",40987345, 890000.0);

        System.out.println("Account 1");
        b1.deposite(567890);
        b1.withdraw(234567);

        System.out.println("Account 2");
        b2.deposite(98765);
        b2.withdraw(987654);

        
     }
}