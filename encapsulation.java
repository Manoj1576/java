package oops;


class mobile2{
	private double balance;
	
	void deposite(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("balance :"+balance);
		}
		else {
			System.out.println("invalid deposite");
		}
	}
	
	void withdraw(double amount) {
		if(amount<=balance) {
			balance-=amount;
			System.out.println("balance after withdraw :"+balance);
		}
		else {
			System.out.println("insufficient balance");
		}
	}
	

}


public class encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		mobile2 m1=new mobile2();
		m1.deposite(5000);
		m1.withdraw(2000);
	}

}