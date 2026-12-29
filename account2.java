package oops;
import java.util.*;
public class account2 {
	private int accNo;
	private String name;
	private String accType;
	double balance;
	private char[] getbalance;
	account2() {
	    accNo = 0;
	    name = "unknown";
	    accType = "nil";
	    balance = 0.0;
	}
	account2(int accNo, String name, String accType, double balance) {
	    this.accNo = accNo;
	    this.name = name;
	    this.accType = accType;
	    this.balance = balance;
	}	
	void display() {
		System.out.println("Account Number: "+accNo);
		System.out.println("Name: "+name);
		System.out.println("Account type: "+accType);
		System.out.println("Account Balance: "+balance);
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public static void main(String[] args) {
		account2 cl = new account2();
        account2 a = new account2(1011, "kishore", "savings", 9000000.0);
        account2 b = new account2(1021, "kumar", "savings", 7000000.0);
        cl.display();
        a.display();
        b.display();
        account2[] s = new account2[3];
        int index = 0;
        s[index++] = new account2(1031, "manoj", "savings", 6000000.0);
        s[index++] = new account2(1041, "jamal", "savings", 2000000.0);
        s[index++] = new account2(1051, "yasin", "savings", 3000000.0);
        for (int i = 0; i < s.length; i++) {
            s[i].display();
        }
        System.out.println("Old Balance: " + a.getBalance());
        a.setBalance(10);
        System.out.println("Updated Balance: " + a.getBalance());
    }
}