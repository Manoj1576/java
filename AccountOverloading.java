package oops1;

public class AccountOverloading {
    double balance = 10000;

 void deposit(double amount) {
     balance = balance + amount;
     System.out.println("Cash Deposit: " + amount);
     System.out.println("Balance: " + balance);
 }

 void deposit(double amount, String description) {
     balance = balance + amount;
     System.out.println("Deposit: " + amount);
     System.out.println("Description: " + description);
     System.out.println("Balance: " + balance);
 }

 void deposit(double amount, String description, int transactionId) {
     balance = balance + amount;
     System.out.println("Deposit: " + amount);
     System.out.println("Description: " + description);
     System.out.println("Transaction ID: " + transactionId);
     System.out.println("Balance: " + balance);
 }

//Method 1: Normal withdrawal
void withdraw(double amount) {

  if (amount <= balance && amount > 0) {
      balance = balance - amount;

      System.out.println("Cash Withdraw: " + amount);
      System.out.println("Balance: " + balance);
  }
  else {
      System.out.println("Insufficient balance or invalid amount");
  }
}

void withdraw(double amount, String purpose) {
  if (amount <= balance && amount > 0) {
      balance = balance - amount;
      System.out.println("Withdraw: " + amount);
      System.out.println("Purpose: " + purpose);
      System.out.println("Balance: " + balance);
  }
  else {
      System.out.println("Insufficient balance or invalid amount");
  }
}

void withdraw(double amount, String purpose, int pin) {
  if (amount <= balance && amount > 0) {
      balance = balance - amount;
      System.out.println("Withdraw: " + amount);
      System.out.println("Purpose: " + purpose);
      System.out.println("PIN: " + pin);
      System.out.println("Balance: " + balance);
  }
  else {
      System.out.println("Insufficient balance or invalid amount");
  }
}



}
